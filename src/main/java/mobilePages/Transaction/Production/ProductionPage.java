package mobilePages.Transaction.Production;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import mobilePages.Master.Products.ProductCreationPage;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class ProductionPage extends WebDriverUtility {
	String CLASS_NAME = Thread.currentThread().getStackTrace()[1].getClassName();

	
	
	
	@AndroidFindBy(xpath = "//android.widget.Spinner[@content-desc=\"Finished Goods\"]")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeScrollView/XCUIElementTypeOther[1]/XCUIElementTypeOther[1]/XCUIElementTypeOther/XCUIElementTypeButton")
	private WebElement finishedGoods;

	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id=\"cloud.effiasoft.justbillingstd:id/edt_production_quantity\"]")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeScrollView/XCUIElementTypeOther[1]/XCUIElementTypeOther[2]/XCUIElementTypeOther/XCUIElementTypeOther")
	private WebElement quantity;

	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id=\"cloud.effiasoft.justbillingstd:id/search_box\"]")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeTextField[@value=\"Type here to search\"]")
	private WebElement searchBar;

	@AndroidFindBy(xpath = "//android.widget.LinearLayout[@resource-id=\"cloud.effiasoft.justbillingstd:id/btn_production_proceed\"]/android.widget.FrameLayout")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"forward white\"]")
	private WebElement proceedBtn;

	@AndroidFindBy(xpath = "//android.widget.FrameLayout[@resource-id=\"cloud.effiasoft.justbillingstd:id/frmAdd\"]")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"iconsAddDark\"]")
	private WebElement addRawElements;

	@AndroidFindBy(xpath = "//android.widget.Spinner[@content-desc=\"Product\"]")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeScrollView/XCUIElementTypeOther[1]/XCUIElementTypeOther[1]/XCUIElementTypeOther/XCUIElementTypeButton")
	private WebElement rawProduct;

	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id=\"cloud.effiasoft.justbillingstd:id/search_box\"]")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeTextField[@value=\"Type here to search\"]")
	private WebElement searchMaterial;

	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id=\"cloud.effiasoft.justbillingstd:id/edt_quantity\"]")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeScrollView/XCUIElementTypeOther[1]/XCUIElementTypeOther[2]/XCUIElementTypeOther")
	private WebElement quant;

	@AndroidFindBy(xpath = "//android.widget.Button[@resource-id=\"cloud.effiasoft.justbillingstd:id/menu_save\"]")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"SAVE\"]")
	private WebElement saveBtn;

	@AndroidFindBy(xpath = "//android.widget.FrameLayout[@resource-id=\"cloud.effiasoft.justbillingstd:id/frmProceed\"]")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"iconsForwardWhite\"]")
	private WebElement proceedOnRawMaterials;

	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id=\"cloud.effiasoft.justbillingstd:id/edt_labor_cost\"]")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeScrollView/XCUIElementTypeOther[1]/XCUIElementTypeOther[1]/XCUIElementTypeOther")
	private WebElement laborCost;
	
	@iOSXCUITFindBy(xpath="(//XCUIElementTypeButton[@name=\"iconsCloseDark\"])[1]")private WebElement clearBtn1;

	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id=\"cloud.effiasoft.justbillingstd:id/edt_loading_cost\"]")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeScrollView/XCUIElementTypeOther[1]/XCUIElementTypeOther[2]/XCUIElementTypeOther")
	private WebElement loadingCost;
	@iOSXCUITFindBy(xpath="(//XCUIElementTypeButton[@name=\"iconsCloseDark\"])[2]")private WebElement clearBtn2;
	@iOSXCUITFindBy(xpath="(//XCUIElementTypeButton[@name=\"iconsCloseDark\"])[3]")private WebElement clearBtn3;
	@iOSXCUITFindBy(xpath="(//XCUIElementTypeButton[@name=\"iconsCloseDark\"])[4]")private WebElement clearBtn4;
	@iOSXCUITFindBy(xpath="(//XCUIElementTypeButton[@name=\"iconsCloseDark\"])[5]")private WebElement clearBtn5;
	@iOSXCUITFindBy(xpath="(//XCUIElementTypeButton[@name=\"iconsCloseDark\"])[6]")private WebElement clearBtn6;




	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id=\"cloud.effiasoft.justbillingstd:id/edt_over_head_cost\"]")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeScrollView/XCUIElementTypeOther[1]/XCUIElementTypeOther[3]/XCUIElementTypeOther")
	private WebElement headCost;

	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id=\"cloud.effiasoft.justbillingstd:id/edt_wastage_cost\"]")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeScrollView/XCUIElementTypeOther[1]/XCUIElementTypeOther[4]/XCUIElementTypeOther")
	private WebElement wastageCost;

	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id=\"cloud.effiasoft.justbillingstd:id/edt_material_cost\"]")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeScrollView/XCUIElementTypeOther[1]/XCUIElementTypeOther[5]/XCUIElementTypeOther")
	private WebElement materialCost;

	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id=\"cloud.effiasoft.justbillingstd:id/edt_unit_price\"]")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeScrollView/XCUIElementTypeOther[1]/XCUIElementTypeOther[6]/XCUIElementTypeOther")
	private WebElement unitPrice;

	@AndroidFindBy(xpath = "//android.widget.LinearLayout[@resource-id=\"cloud.effiasoft.justbillingstd:id/btn_finish\"]/android.widget.FrameLayout")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"forward white\"]")
	private WebElement finishButton;

	@AndroidFindBy(xpath = "//android.widget.ImageButton[@resource-id=\"cloud.effiasoft.justbillingstd:id/fbNegative\"]")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"Save as Production\"]")
	private WebElement saveAsProduction;

	@AndroidFindBy(xpath = "//android.widget.ImageButton[@resource-id=\"cloud.effiasoft.justbillingstd:id/fbPositive\"]")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"Save as BOM\"]")
	private WebElement saveAsBOM;

	@AndroidFindBy(xpath = "//android.widget.TextView[@resource-id=\"cloud.effiasoft.justbillingstd:id/tvGrandTotal\"]")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name=\"Grand Total\"]/following-sibling::XCUIElementTypeStaticText[1]")
	private WebElement grandTotal;

	@AndroidFindBy(xpath = "//android.widget.RelativeLayout[@resource-id=\"cloud.effiasoft.justbillingstd:id/rlNext\"]")
	private WebElement nextProduction;

	@AndroidFindBy(uiAutomator = "new UiSelector().resourceId(\"cloud.effiasoft.justbillingstd:id/img_back\")")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"iconsBackDark\"]")
	private WebElement backIcon;

	@AndroidFindBy(uiAutomator = "new UiSelector().description(\"Navigate up\")")
	@iOSXCUITFindBy(xpath="(//XCUIElementTypeButton[@name=\"iconsBackDark\"])[1]")
	private WebElement backBtnInPrdocution;

	@AndroidFindBy(xpath = "//android.widget.TextView[@resource-id=\"cloud.effiasoft.justbillingstd:id/tvMsg\"]")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeTextView[@name=\"Please add stock for this product(s)\"]")
	private WebElement errorTxt;

	@AndroidFindBy(xpath = "//android.widget.TextView[@resource-id=\"cloud.effiasoft.justbillingstd:id/tvTitle\"]")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name=\"Information\"]")
	private WebElement errorHeader;

	@AndroidFindBy(xpath = "//android.widget.ImageButton[@content-desc=\"Just Billing\"]")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name=\"Yes\"]")
	private WebElement okButtonInProduction;
	
	
	@AndroidFindBy(xpath = "//android.widget.ImageView[@content-desc=\"Close\"]")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='How do you want to save?']/following-sibling::XCUIElementTypeButton[1]")
	private WebElement closeBtn;
	
	@AndroidFindBy(xpath = "//android.widget.LinearLayout[@resource-id=\"cloud.effiasoft.justbillingstd:id/btn_production_cancel\"]/android.widget.FrameLayout")
	@iOSXCUITFindBy(xpath="(//XCUIElementTypeButton[@name=\"iconsCloseDark\"])[2]")
	private WebElement cancelBtnOnProduction;
	
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"Return\"]")
	private WebElement returnEle;


		public ProductionPage() {
			PageFactory.initElements(new AppiumFieldDecorator(DriverManager.getMobileDriver()), this);
		}

		String TIMEOUT = new PropertyFileUtility().getPropertyFileData("timeout", IpathConstant.propertyFIlepath);

		public void clickOnFinishedGoods() {
			try {
				clickCustom(finishedGoods, "Finished Goods", TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(ProductionPage.class).info(CLASS_NAME + "-" + "Finished Goods clicked successfully");
				waitForElementVisibility(searchBar, TIMEOUT, DriverManager.getMobileDriver());
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click Finished Goods: " + e.getMessage());
				throw e;
			}
		}

		public void enterDatainFinishedGoods(String makeProduct) {
			try {
				waitForElementVisibility(searchBar, TIMEOUT, DriverManager.getMobileDriver());
				sendKeys(searchBar, "searchbar", makeProduct, TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(ProductionPage.class).info(CLASS_NAME + "-" + "makeProduct value entered successfully");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to enter makeProduct: " + e.getMessage());
				throw e;
			}
		}

		public void enterDatainQuantity(String qunt, String platform) {
			if (platform.equalsIgnoreCase("android"))
			{
			try {
				waitForElementVisibility(quantity, TIMEOUT, DriverManager.getMobileDriver());
				sendKeys(quantity, "quantity", qunt, TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(ProductionPage.class).info(CLASS_NAME + "-" + "value in quantity entered successfully");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to enter quantity: " + e.getMessage());
				throw e;
			}
			}
			else {
				try {
					waitForElementVisibility(quantity, TIMEOUT, DriverManager.getMobileDriver());
					sendKeys(quantity, "quantity", qunt, TIMEOUT, DriverManager.getMobileDriver());
					WebElement space=DriverManager.getMobileDriver().findElement(By.xpath("(//XCUIElementTypeOther[@name=\"Horizontal scroll bar, 1 page\"])[2]"));
					clickCustom(space, " spce", TIMEOUT, DriverManager.getMobileDriver());

					BaseTest.getLogger(ProductionPage.class).info(CLASS_NAME + "-" + "value in quantity entered successfully");
				} catch (Exception e) {
					BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to enter quantity: " + e.getMessage());
					throw e;
				}
				
				
			}
		}
		
		
		public void spaceMethod()
		{
			try {
				
				WebElement space=DriverManager.getMobileDriver().findElement(By.xpath("(//XCUIElementTypeOther[@name=\"Horizontal scroll bar, 1 page\"])[2]"));
				clickCustom(space, " spce", TIMEOUT, DriverManager.getMobileDriver());

				BaseTest.getLogger(ProductionPage.class).info(CLASS_NAME + "-" + "value in quantity entered successfully");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to enter quantity: " + e.getMessage());
				throw e;
			}
			
			
		}
		

		public void clickOnProceedBtn() {
			try {
				waitForElementVisibility(proceedBtn, TIMEOUT, DriverManager.getMobileDriver());
				clickCustom(proceedBtn, "Proceed Button", TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(ProductionPage.class).info(CLASS_NAME + "-" + "Proceed Button clicked successfully");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click Proceed Button: " + e.getMessage());
				throw e;
			}
		}

		public void clickOnAddRawMaterials() {
			try {
				waitForElementVisibility(addRawElements, TIMEOUT, DriverManager.getMobileDriver());
				clickCustom(addRawElements, "addRawElements", TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(ProductionPage.class).info(CLASS_NAME + "-" + "addRawElements clicked successfully");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click addRawElements: " + e.getMessage());
				throw e;
			}
		}

		public void clickOnProductSearch() {
			try {
				waitForElementVisibility(rawProduct, TIMEOUT, DriverManager.getMobileDriver());
				clickCustom(rawProduct, "rawProduct", TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(ProductionPage.class).info(CLASS_NAME + "-" + "rawProduct clicked successfully");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click rawProduct: " + e.getMessage());
				throw e;
			}
		}

		public void enterDatainSearchProduct(String makeProduct) {
			try {
				waitForElementVisibility(searchMaterial, TIMEOUT, DriverManager.getMobileDriver());
				sendKeys(searchMaterial, "product search", makeProduct, TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(ProductionPage.class).info(CLASS_NAME + "-" + "product search value entered successfully");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to enter makeProduct: " + e.getMessage());
				throw e;
			}
		}

		public void enterDatainRawQuantity(String qunt) {
			try {
				waitForElementVisibility(quant, TIMEOUT, DriverManager.getMobileDriver());
				sendKeys(quant, "quantity", qunt, TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(ProductionPage.class).info(CLASS_NAME + "-" + "value in quantity entered successfully");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to enter quantity: " + e.getMessage());
				throw e;
			}
		}

		public void clickOnSavBtn() {
			try {
				//waitForElementVisibility(saveBtn, timeout, DriverManager.getMobileDriver());
				clickCustom(saveBtn, "saveBtn", TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(ProductionPage.class).info(CLASS_NAME + "-" + "saveBtn clicked successfully");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click saveBtn: " + e.getMessage());
				throw e;
			}
		}

		public void clickOnProceedOnRawMaterials() {
			try {
				//waitForElementVisibility(proceedOnRawMaterials, timeout, DriverManager.getMobileDriver());
				clickCustom(proceedOnRawMaterials, "proceedOnRawMaterials", TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(ProductionPage.class).info(CLASS_NAME + "-" + "proceedOnRawMaterials clicked successfully");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click proceedOnRawMaterials: " + e.getMessage());
				throw e;
			}
		}

		public Map<String, Float> enterDatainCosts() {
			Random r = new Random();
			float laborC = r.nextInt(251) + 50;
			float loadingC = r.nextInt(91) + 10;
			float overheadC = r.nextInt(91) + 10;
			float wastageC = r.nextInt(91) + 10;

			Map<String, Float> costs = new HashMap<>();
			costs.put("laborCost", laborC);
			costs.put("loadingCost", loadingC);
			costs.put("overheadCost", overheadC);
			costs.put("wastageCost", wastageC);

			try {
				//waitForElementVisibility(laborCost, timeout, DriverManager.getMobileDriver());
				clickCustom(clearBtn1, "clearBtn1", TIMEOUT, DriverManager.getMobileDriver());
				//clearCustom(laborCost, "laborCost", timeout, DriverManager.getMobileDriver());
				sendKeys(laborCost, "laborCost", String.valueOf(laborC), TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(ProductionPage.class).info(CLASS_NAME + "-" + "Labor cost entered successfully: " + laborC);
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to enter labor cost: " + e.getMessage());
				throw e;
			}

			try {
				//waitForElementVisibility(loadingCost, timeout, DriverManager.getMobileDriver());
				clickCustom(clearBtn2, "clearBtn1", TIMEOUT, DriverManager.getMobileDriver());
				//clearCustom(loadingCost, "loadingCost", timeout, DriverManager.getMobileDriver());
				sendKeys(loadingCost, "loadingCost", String.valueOf(loadingC), TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(ProductionPage.class).info(CLASS_NAME + "-" + "Loading cost entered successfully: " + loadingC);
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to enter loading cost: " + e.getMessage());
				throw e;
			}

			try {
				//waitForElementVisibility(headCost, timeout, DriverManager.getMobileDriver());
				clickCustom(clearBtn3, "headCost", TIMEOUT, DriverManager.getMobileDriver());
				//clearCustom(headCost, "headCost", timeout, DriverManager.getMobileDriver());
				sendKeys(headCost, "headCost", String.valueOf(overheadC), TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(ProductionPage.class).info(CLASS_NAME + "-" + "Overhead cost entered successfully: " + overheadC);
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to enter overhead cost: " + e.getMessage());
				throw e;
			}

			try {
				//scrollToElementByText("Wastage Cost", DriverManager.getMobileDriver());
				//waitForElementVisibility(wastageCost, timeout, DriverManager.getMobileDriver());
				clickCustom(clearBtn4, "wastageCost", TIMEOUT, DriverManager.getMobileDriver());
				//clearCustom(wastageCost, "wastageCost", timeout, DriverManager.getMobileDriver());
				sendKeys(wastageCost, "wastageCost", String.valueOf(wastageC), TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(ProductionPage.class).info(CLASS_NAME + "-" + "Wastage cost entered successfully: " + wastageC);
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to enter wastage cost: " + e.getMessage());
				throw e;
			}
            returnEle.click();
			return costs;
		}
		
		
		

		public float fetchMaterialCost(String platform) {
			
			if(platform.equalsIgnoreCase("android"))
			{
			try {
				String materialC = getElementText(materialCost, DriverManager.getMobileDriver(), "text");
				float materialCostValue = extractNumericValue(materialC);
				BaseTest.getLogger(ProductionPage.class).info(CLASS_NAME + "-" + "Material Cost fetched successfully: " + materialCostValue);
				return materialCostValue;
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to fetch material cost: " + e.getMessage());
				throw e;
			}
			}
			
			else {
				try {
				WebElement Rawmaterial=DriverManager.getMobileDriver().findElement(By.xpath("(//XCUIElementTypeTextField[contains(@value, '.')])[5]"));
				String materialc=getElementText(Rawmaterial, DriverManager.getMobileDriver(), "value");
				float materialCostValue = extractNumericValue(materialc);
				BaseTest.getLogger(ProductionPage.class).info(CLASS_NAME + "-" + "Material Cost fetched successfully: " + materialCostValue);
				return materialCostValue;
			}catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to fetch material cost: " + e.getMessage());
				throw e;
			}
			}
		}
		
		
		
		
		

		public float fetchUnitPrice(String platform) {
			if(platform.equalsIgnoreCase("android"))

			try {
				String unitPriceRaw = getAttributeValue(unitPrice, DriverManager.getMobileDriver(), TIMEOUT, "text");
				float unitPriceValue = extractNumericValue(unitPriceRaw);
				return unitPriceValue;
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to fetch unit price: " + e.getMessage());
				throw e;
			}
			
			else {
				try {
					WebElement Rawmaterial=DriverManager.getMobileDriver().findElement(By.xpath("(//XCUIElementTypeTextField[contains(@value, '.')])[6]"));
					String materialc=getAttributeValue(Rawmaterial, DriverManager.getMobileDriver(), TIMEOUT, "value");
					float materialCostValue = extractNumericValue(materialc);
					BaseTest.getLogger(ProductionPage.class).info(CLASS_NAME + "-" + "Material Cost fetched successfully: " + materialCostValue);
					return materialCostValue;
				}catch (Exception e) {
					BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to fetch material cost: " + e.getMessage());
					throw e;
				}
				
				
			}
		}
		
		
		
		

		public float fetchGrandTotal(String platform) {
			if(platform.equalsIgnoreCase("android"))
			{
			
			try {
				scrollToElementByText("Grand Total", DriverManager.getMobileDriver());
				String grandTotalRaw = getAttributeValue(grandTotal, DriverManager.getMobileDriver(), TIMEOUT, "text");
				float grandTotalValue = extractNumericValue(grandTotalRaw);
				return grandTotalValue;
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to fetch grand total: " + e.getMessage());
				throw e;
			}
			}
			else {
				try {
					scrollToElementByText("Grand Total", DriverManager.getMobileDriver());
					String grandTotalRaw = getAttributeValue(grandTotal, DriverManager.getMobileDriver(), TIMEOUT, "name");
					float grandTotalValue = extractNumericValue(grandTotalRaw);
					return grandTotalValue;
				} catch (Exception e) {
					BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to fetch grand total: " + e.getMessage());
					throw e;
				}
				
			}
		}

		public void clickOnFinishBtn() {
			try {
				waitForElementVisibility(finishButton, TIMEOUT, DriverManager.getMobileDriver());
				clickCustom(finishButton, "finishButton", TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(ProductionPage.class).info(CLASS_NAME + "-" + "Finish button clicked successfully");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click finish button: " + e.getMessage());
				throw e;
			}
		}

		public float extractNumericValue(String input) {
			try {
				if (input == null || input.isEmpty()) {
					return 0.0f;
				}
				String numericString = input.replaceAll("[^0-9.]", "");
				Pattern pattern = Pattern.compile("\\d*\\.?\\d*");
				Matcher matcher = pattern.matcher(numericString);
				if (matcher.find()) {
					return Float.parseFloat(matcher.group());
				}
				return 0.0f;
			} catch (NumberFormatException e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to parse numeric value from: " + input);
				throw e;
			}
		}

		public float calculateUnitPrice(Map<String, Float> costs, float materialCost, int numberOfUnits) {
			try {
				float totalCost = costs.get("laborCost") + costs.get("loadingCost") + costs.get("overheadCost")
						+ costs.get("wastageCost") + materialCost;
				return totalCost / numberOfUnits;
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to calculate unit price: " + e.getMessage());
				throw e;
			}
		}

		public void clickOnSaveAsProduction() {
			try {
				//waitForElementVisibility(saveAsProduction, timeout, DriverManager.getMobileDriver());
				clickCustom(saveAsProduction, "saveAsProduction", TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(ProductionPage.class).info(CLASS_NAME + "-" + "saveAsProduction clicked successfully");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click saveAsProduction: " + e.getMessage());
				throw e;
			}
		}

		public void clickOnSaveAsBOM() {
			try {
				//waitForElementVisibility(saveAsBOM, timeout, DriverManager.getMobileDriver());
				clickCustom(saveAsBOM, "saveAsBOM", TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(ProductionPage.class).info(CLASS_NAME + "-" + "saveAsBOM clicked successfully");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click saveAsBOM: " + e.getMessage());
				throw e;
			}
		}

		public void clickOnCancelBtn() {
			try {
				waitForElementVisibility(cancelBtnOnProduction, TIMEOUT, DriverManager.getMobileDriver());
				clickCustom(cancelBtnOnProduction, "cancelBtnOnProduction", TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(ProductionPage.class).info(CLASS_NAME + "-" + "cancelBtnOnProduction clicked successfully");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click cancelBtnOnProduction: " + e.getMessage());
				throw e;
			}
		}

		public void clickOnNextProduction() {
			try {
				waitForElementVisibility(nextProduction, TIMEOUT, DriverManager.getMobileDriver());
				clickCustom(nextProduction, "nextProduction", TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(ProductionPage.class).info(CLASS_NAME + "-" + "nextProduction clicked successfully");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click nextProduction: " + e.getMessage());
				throw e;
			}
		}

		public void clickOnBackIcon() {
			try {
				waitForElementVisibility(backIcon, TIMEOUT, DriverManager.getMobileDriver());
				clickCustom(backIcon, "backIcon", TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(ProductionPage.class).info(CLASS_NAME + "-" + "backIcon clicked successfully");
			} catch (Exception e) {
				try {
					DriverManager.getMobileDriver().navigate().back();
					BaseTest.getLogger(ProductionPage.class).info(CLASS_NAME + "-" + "back icon clicked successfully using navigate back");

				}catch (Exception ex) {
					BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "back icon not clicked", ex.getMessage());
					throw ex;
				}
			}
		}

		public void clickOnBackBtnOnProduction() {
			try {
				waitForElementVisibility(backBtnInPrdocution, TIMEOUT, DriverManager.getMobileDriver());
				clickCustom(backBtnInPrdocution, "backBtnInPrdocution", TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(ProductionPage.class).info(CLASS_NAME + "-" + "backBtnInPrdocution clicked successfully");
			} catch (Exception e) {
				try {
					DriverManager.getMobileDriver().navigate().back();
					BaseTest.getLogger(ProductionPage.class).info(CLASS_NAME + "-" + "back icon clicked successfully using navigate back");

				}catch (Exception ex) {
					BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "back icon not clicked", ex.getMessage());
					throw ex;
				}
			}
		}

		public String errorHeader(String platform) {
			if(platform.equalsIgnoreCase("android"))
			{
			try {
				waitForElementVisibility(errorHeader, TIMEOUT, DriverManager.getMobileDriver());
				String erHead = getAttributeValue(errorHeader, DriverManager.getMobileDriver(), TIMEOUT, "text");
				BaseTest.getLogger(ProductionPage.class).info(CLASS_NAME + "-" + "errorHeader fetched successfully");
				return erHead;
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to fetch error header: " + e.getMessage());
				throw e;
			}
			}
			
			else
			{
				try {
					waitForElementVisibility(errorHeader, TIMEOUT, DriverManager.getMobileDriver());
					String erHead = getAttributeValue(errorHeader, DriverManager.getMobileDriver(), TIMEOUT, "name");
					BaseTest.getLogger(ProductionPage.class).info(CLASS_NAME + "-" + "errorHeader fetched successfully");
					return erHead;
				} catch (Exception e) {
					BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to fetch error header: " + e.getMessage());
					throw e;
				}
			}
		}
		
		public String errorTxt(String platform) {
			if(platform.equalsIgnoreCase("android"))
			{
			try {
				waitForElementVisibility(errorTxt, TIMEOUT, DriverManager.getMobileDriver());
				String erTxt = getAttributeValue(errorTxt, DriverManager.getMobileDriver(), TIMEOUT, "text");
				BaseTest.getLogger(ProductionPage.class).info(CLASS_NAME + "-" + "errorTxt fetched successfully");
				waitForElementVisibility(okButtonInProduction, TIMEOUT, DriverManager.getMobileDriver());
				return erTxt;
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to fetch error text: " + e.getMessage());
				throw e;
			}
			}
			else {
				try {
					waitForElementVisibility(errorTxt, TIMEOUT, DriverManager.getMobileDriver());
					String erTxt = getAttributeValue(errorTxt, DriverManager.getMobileDriver(), TIMEOUT, "name");
					BaseTest.getLogger(ProductionPage.class).info(CLASS_NAME + "-" + "errorTxt fetched successfully");
					waitForElementVisibility(okButtonInProduction, TIMEOUT, DriverManager.getMobileDriver());
					return erTxt;
				} catch (Exception e) {
					BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to fetch error text: " + e.getMessage());
					throw e;
				}
				
			}
		}

		
		
		
		public void clickOnOkBtnOnProduction() {
			try {
				waitForElementVisibility(okButtonInProduction, TIMEOUT, DriverManager.getMobileDriver());
				clickCustom(okButtonInProduction, "okButtonInProduction", TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(ProductionPage.class).info(CLASS_NAME + "-" + "okButtonInProduction clicked successfully");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click okButtonInProduction: " + e.getMessage());
				throw e;
			}
		}
		
		public void clickOnCloseBtn() {
			try {
				waitForElementVisibility(closeBtn, TIMEOUT, DriverManager.getMobileDriver());
				clickCustom(closeBtn, "closeBtn", TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(ProductCreationPage.class).info(CLASS_NAME + "-" + "closeBtn clicked successfully");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "closeBtn not clicked", e.getMessage());
				throw e;
			}
		}
	}