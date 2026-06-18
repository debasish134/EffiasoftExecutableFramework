package mobilePages.Master.Products;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import com.github.javafaker.Faker;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.TouchAction;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import io.appium.java_client.touch.offset.PointOption;
import mobilePages.Master.ProductCategories.ProductCategoryCreationPage;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;


public class ProductCreationPage extends WebDriverUtility {
	private List<Map<String, String>> productDetailsList = new ArrayList<>();
	String CLASS_NAME = Thread.currentThread().getStackTrace()[1].getClassName();

	// Product creation data
	// @AndroidFindBy(accessibility = "Add")private WebElement
	// productcreationAddicon;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/action_add")
	@iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='iconsAddDark']")
	private WebElement productCreationAddIcon;
	
	
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Product Name']")
	@iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='title-label' and @label='Product Name']")
	private WebElement productNameHeader;
	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='cloud.effiasoft.justbillingstd:id/edt_product_name']")
	@iOSXCUITFindBy(xpath = "//XCUIElementTypeScrollView/XCUIElementTypeOther[1]/XCUIElementTypeOther[1]/XCUIElementTypeTextField[1]")
	private WebElement productNameTextField;
	@AndroidFindBy(xpath = "//android.widget.TextView[@resource-id=\"cloud.effiasoft.justbillingstd:id/headerTxtView\" and @text=\"Product Code\"]")
	@iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='title-label' and @label='Product Code']")
	private WebElement productCodeHeader;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/edt_product_code")
	@iOSXCUITFindBy(xpath = "//XCUIElementTypeScrollView/XCUIElementTypeOther[1]/XCUIElementTypeOther[1]/XCUIElementTypeTextField[2]")
	private WebElement productCodeTextField;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/tv_Pricing_Info")

	@iOSXCUITFindBy(xpath = "//XCUIElementTypeScrollView/XCUIElementTypeOther[1]/XCUIElementTypeOther[2]/XCUIElementTypeOther")
	private WebElement gap_Section;

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/tv_Pricing_Info")
	@iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Pricing']")
	private WebElement pricingSectionIcon;

	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='cloud.effiasoft.justbillingstd:id/et_product_price']")
	@iOSXCUITFindBy(xpath = "//XCUIElementTypeScrollView/XCUIElementTypeOther[1]/XCUIElementTypeOther[3]/XCUIElementTypeOther[1]/XCUIElementTypeOther[2]/XCUIElementTypeOther[1]/XCUIElementTypeOther/XCUIElementTypeTextField")
	private WebElement unitPriceTextField;

	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='cloud.effiasoft.justbillingstd:id/et_max_retail_price']")
	private WebElement maximumRetailPrice;

	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='cloud.effiasoft.justbillingstd:id/et_min_selling_price']")
	private WebElement minimumSellingPrice;

	@AndroidFindBy(xpath = "//android.widget.Button[@resource-id=\"cloud.effiasoft.justbillingstd:id/action_save\"]")
	private WebElement saveButtonOrderProduct;
	// cloud.effiasoft.justbillingstd:id/action_save
	@AndroidFindBy(xpath = "//android.widget.Button[@resource-id=\"cloud.effiasoft.justbillingstd:id/action_save_icon\"]")
	@iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='SAVE' and @label='SAVE']")
	private WebElement saveButton;

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/action_save")
	private WebElement variantSaveButton;

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/action_inventory_save")
	@iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='SAVE' and @label='SAVE']")
	private WebElement saveIcon;

	@AndroidFindBy(xpath = "//android.widget.Spinner[@content-desc='Category']/child::android.widget.RelativeLayout[@resource-id='cloud.effiasoft.justbillingstd:id/rootView']")
	@iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Category']/preceding-sibling::XCUIElementTypeButton")
	private WebElement categoryDropdown;

	@AndroidFindBy(xpath = "//android.widget.Spinner[@resource-id='cloud.effiasoft.justbillingstd:id/spn_unit']/child::android.widget.RelativeLayout[@resource-id='cloud.effiasoft.justbillingstd:id/rootView']")
	private WebElement unitDropdown;

	@AndroidFindBy(xpath = "//android.widget.Spinner[@resource-id='cloud.effiasoft.justbillingstd:id/spn_tax_group']/child::android.widget.RelativeLayout[@resource-id='cloud.effiasoft.justbillingstd:id/rootView']")
	private WebElement taxGroupDropdown;

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/tvTitle")
	private WebElement selectCategoryDropdown_Value;

	@AndroidFindBy(xpath = "//android.widget.Spinner[@resource-id='cloud.effiasoft.justbillingstd:id/spn_brand']/child::android.widget.RelativeLayout[@resource-id='cloud.effiasoft.justbillingstd:id/rootView']")
	private WebElement brandDropdown;

	@AndroidFindBy(xpath = "//android.widget.Spinner[@resource-id='cloud.effiasoft.justbillingstd:id/spn_department']/child::android.widget.RelativeLayout[@resource-id='cloud.effiasoft.justbillingstd:id/rootView']")
	@iOSXCUITFindBy(xpath = "//XCUIElementTypeScrollView/XCUIElementTypeOther[1]/XCUIElementTypeOther[3]/XCUIElementTypeOther/XCUIElementTypeOther[3]/XCUIElementTypeOther/XCUIElementTypeButton")
	private WebElement departmentDropdown;

	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Product Description']")
	private WebElement productDescriptioncHeader;
	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='cloud.effiasoft.justbillingstd:id/edt_description']")
	private WebElement productDescriptionTextField;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/tv_Attributes_Info")
	private @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='ATTRIBUTES']") WebElement attributeSection;

	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Procurement Method']")
	@iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Procurement Method\"]")
	private WebElement procurementMethodHeader;

	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Manage By']")
	@iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Manage By']")
	private WebElement manageByHeader;
	@AndroidFindBy(xpath = "//android.widget.Spinner[@content-desc='Procurement Method']/child::android.widget.RelativeLayout[@resource-id='cloud.effiasoft.justbillingstd:id/rootView']")
	private WebElement procurementMethodDropdown;

	@AndroidFindBy(xpath = "//android.widget.Spinner[@content-desc='Manage By']/child::android.widget.RelativeLayout[@resource-id='cloud.effiasoft.justbillingstd:id/rootView']")
	@iOSXCUITFindBy(xpath = "//XCUIElementTypeScrollView/XCUIElementTypeOther[1]/XCUIElementTypeOther[3]/XCUIElementTypeOther/XCUIElementTypeOther[6]/XCUIElementTypeOther/XCUIElementTypeButton")
	private WebElement manageByDropdown;

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/btn_modifiers")
	@iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"SELECT MODIFIER\"]")
	private WebElement selectModifierBtn;

	@AndroidFindBy(xpath = "(//android.widget.CheckBox[@resource-id='cloud.effiasoft.justbillingstd:id/checkbox_modifier'])[last()]")
	private WebElement modifierProductRadioBtn;

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/fbPositive")
	@iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"forward white\"]")
	private WebElement modifierProductSaveBtn;
	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/ll_ok")
	private WebElement modifierProductSaveBtnEle;

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/chk_allow_negative")
	@iOSXCUITFindBy(xpath = "(//XCUIElementTypeButton[@name=\"trialCheckbox unchecked\"])[4]")
	private WebElement nonAllowNegativeStockRadioBtn;

	// price catalog dropdown
	@AndroidFindBy(xpath = "//android.widget.Spinner[@resource-id='cloud.effiasoft.justbillingstd:id/spn_price_list']/child::android.widget.RelativeLayout[@resource-id='cloud.effiasoft.justbillingstd:id/rootView']")

	@iOSXCUITFindBy(xpath = "//XCUIElementTypeTextField[@value='Standard Sales Price']")
	private WebElement priceCatalogDropdown;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/search_box")
	@iOSXCUITFindBy(xpath = "//XCUIElementTypeTextField[@value='Type here to search']")
	private WebElement priceCatalogSearchField;

	@iOSXCUITFindBy(xpath = "//XCUIElementTypeTextField[@value='Type here to search']")
	private WebElement producttypeSearcBar;
	// dropdown search bar
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/search_box")
	private WebElement dropdownSearchIcon;

	@AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Allow Negative Stock\"]/following-sibling::android.widget.CheckBox[@resource-id=\"cloud.effiasoft.justbillingstd:id/chk_allow_negative\"]")
	@iOSXCUITFindBy(xpath = "(//XCUIElementTypeButton[@name=\"trialCheckbox unchecked\"])[4]")
	private WebElement allowNegativeStockCheckBox;

	@AndroidFindBy(accessibility = "Navigate up")
	private WebElement backIcon;

	@AndroidFindBy(xpath = "//android.widget.TextView[@resource-id=\"cloud.effiasoft.justbillingstd:id/tvTitle\" and @text=\"Finished Products\"]")
	@iOSXCUITFindBy(xpath = "//XCUIElementTypeScrollView/XCUIElementTypeOther[1]/XCUIElementTypeOther[3]/XCUIElementTypeOther/XCUIElementTypeOther[4]/XCUIElementTypeOther/XCUIElementTypeButton")
	private WebElement productTypeDropDown;

	@AndroidFindBy(xpath = "//android.widget.TextView[@resource-id=\"cloud.effiasoft.justbillingstd:id/tvTitle\" and @text=\"Raw Materials\"]")
	private WebElement rawMaterialOption;

	@AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='cloud.effiasoft.justbillingstd:id/tvTitle' and @text='Service Item']")
	private WebElement serviceItemOption;

	@AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='cloud.effiasoft.justbillingstd:id/tvTitle' and @text='Metric Products']")
	private WebElement metricItemOption;

	@AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Allow Negative Stock\"]")
	private WebElement allowNegativeStockTxt;

	@AndroidFindBy(xpath = "//android.widget.TextView[@resource-id=\"cloud.effiasoft.justbillingstd:id/tvTitle\" and @text=\"BUY\"]")
	@iOSXCUITFindBy(xpath = "//XCUIElementTypeScrollView/XCUIElementTypeOther[1]/XCUIElementTypeOther[3]/XCUIElementTypeOther/XCUIElementTypeOther[5]/XCUIElementTypeOther/XCUIElementTypeButton")
	private WebElement procurementMethodDropDown;

	@iOSXCUITFindBy(xpath = "//XCUIElementTypeTextField[@value=\"Type here to search\"]")
	private WebElement procurementMethodDropDownSearchBar;

	@AndroidFindBy(xpath = "//android.widget.TextView[@resource-id=\"cloud.effiasoft.justbillingstd:id/tvTitle\" and @text=\"MAKE\"]")
	private WebElement makeOption;

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/spn_parent_product_code")
	@iOSXCUITFindBy(xpath = "//XCUIElementTypeScrollView/XCUIElementTypeOther[1]/XCUIElementTypeOther[3]/XCUIElementTypeOther/XCUIElementTypeOther[5]/XCUIElementTypeOther/XCUIElementTypeButton")
	private WebElement parentProductDropdown;

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/tvTitle")
	private WebElement firstParentProductOption;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/search_box")
	@iOSXCUITFindBy(xpath = "//XCUIElementTypeTextField[@value=\"Type here to search\"]")
	private WebElement searchBox;

	@AndroidFindBy(xpath = "//android.widget.Spinner[@resource-id='cloud.effiasoft.justbillingstd:id/spn_price_list']/child::android.widget.RelativeLayout[@resource-id='cloud.effiasoft.justbillingstd:id/rootView']")
	@iOSXCUITFindBy(xpath = "//XCUIElementTypeScrollView/XCUIElementTypeOther[1]/XCUIElementTypeOther[3]/XCUIElementTypeOther[1]/XCUIElementTypeOther[1]/XCUIElementTypeOther/XCUIElementTypeButton")
	private WebElement priceCatelogSec;

	@iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Return\"]")
	private WebElement returnEle;

	@AndroidFindBy(id = "com.android.permissioncontroller:id/permission_allow_foreground_only_button")
	private WebElement allowWhileUsingApp;
	@AndroidFindBy(id = "com.android.permissioncontroller:id/permission_allow_all_button")
	private WebElement allowAllApp;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/img_product")
	private WebElement uploadDocumentBtn;
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Gallery']")
	private WebElement galaryIcon;
	@AndroidFindBy(xpath = "(//android.widget.ImageView)[1]")
	private WebElement firstImage;
	
	@AndroidFindBy(xpath = "(//android.widget.ImageView[@resource-id='com.sec.android.gallery3d:id/thumbnail'])[1]")
	private WebElement cameraImageIcon;

	@AndroidFindBy(xpath = "//android.widget.Spinner[@resource-id='cloud.effiasoft.justbillingstd:id/spn_discount']/child::android.widget.RelativeLayout[@resource-id='cloud.effiasoft.justbillingstd:id/rootView']")
	private WebElement discountNameDropdown;

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/chk_fixed_price")
	private WebElement fixedPriceCheckBox;

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/ll_price_cat")
	private WebElement pricecatalogFieldInPreview;

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/errorTxtView")
	private WebElement productCodeErrormsg;

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/tvMsg")
	private WebElement unitPriceAndMRPValidationErrormsgEle;

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/chk_sales_item")
	private WebElement salesItemRadioBtn;

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/chk_purchase_allowed")
	private WebElement purchaseItemRadioBtn;

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/chk_tax_inclusive")
	private WebElement taxInclusiveRadioBtn;

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/frm_btn_clear_image")
	private WebElement imageDeleteIcon;
@AndroidFindBy (id="cloud.effiasoft.justbillingstd:id/fbPositive")
private WebElement yesBtnOnImageDelete;

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/chk_product_active")
	private WebElement activeRadioButton;

	@AndroidFindBy(accessibility = "Add")
	private WebElement variantAddIcon;

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/chk_active")
	private WebElement selectedVariantRadioButton;

	@AndroidFindBy(xpath = "(//android.widget.CheckBox[@resource-id='cloud.effiasoft.justbillingstd:id/checkbox_variant'])[last()]")
	private WebElement lastVariantOption;

	
	@AndroidFindBy(xpath = "(//android.widget.LinearLayout[@resource-id=\"cloud.effiasoft.justbillingstd:id/container\"])[2]")
	private WebElement alertOkButton;

	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/action_save")
	private WebElement quickProdSaveButton;

	public ProductCreationPage() {

		PageFactory.initElements(new AppiumFieldDecorator(DriverManager.getMobileDriver()), this);

	}

	String TIMEOUT = new PropertyFileUtility().getPropertyFileData("timeout", IpathConstant.propertyFIlepath);

	public void clickOnlastVariantOption() {
		try {
			clickCustom(lastVariantOption, "lastVariantoption", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "lastVariantoption clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click lastVariantoption", e);
			throw e;
		}
	}

	public void unMapVariantOption() {
		try {
			clickCustom(selectedVariantRadioButton, "selectedVariantRadioButton", TIMEOUT,
					DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "selectedVariantRadioButton clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click selectedVariantRadioButton", e);
			throw e;
		}
	}

	public void clickOnVariantAddicon() {
		try {
			clickCustom(variantAddIcon, "Variant Add icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCreationPage.class).info(CLASS_NAME + "-" + "variantAddICon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click variantAddICon", e);
			throw e;
		}
	}

	public String productcreationvalidation(String code) {

		try {
			// WebElement ele =
			// DriverManager.getMobileDriver().findElement(AppiumBy.xpath("//android.widget.TextView[@text='"+code+"']"));
			waitForElementVisibility(
					DriverManager.getMobileDriver()
							.findElement(AppiumBy.xpath("//android.widget.TextView[@text='" + code + "']")),
					TIMEOUT, DriverManager.getMobileDriver());
			WebElement ele = DriverManager.getMobileDriver()
					.findElement(AppiumBy.xpath("//android.widget.TextView[@text='" + code + "']"));
			String text = getAttributeValue(ele, DriverManager.getMobileDriver(), TIMEOUT, "text");
			BaseTest.getLogger(ProductCreationPage.class).info(CLASS_NAME + "-" + "procode element identified");
			return text;
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product code element is not found");
			return null;

		}
	}
	
	
	

	/**
	 * Utility method to check if element is displayed.
	 */
	public boolean isElementDisplayed(WebElement ele) {
		try {

			return ele.isDisplayed();
		} catch (Exception e) {
			return false; // Element not found or not visible
		}
	}
	
	
	
	
	//Created By debasish on 21/01/2026
	private void handlePermissionsIfPresent() {
	    try {
	        if (isElementDisplayed(allowWhileUsingApp)) {
	            clickCustom(allowWhileUsingApp, "Allow While Using App", TIMEOUT, DriverManager.getMobileDriver());
	        }

	        if (isElementDisplayed(allowAllApp)) {
	            clickCustom(allowAllApp, "Allow All App", TIMEOUT, DriverManager.getMobileDriver());
	        }

	    } catch (Exception e) {
	        // Permission dialog not shown → safe to ignore
	    }
	}
	
	//Created By Debasish By 22/01/2026
	public void openCameraIcon() {
		try {
			if (isElementDisplayed(cameraImageIcon)) {
	            clickCustom(cameraImageIcon, "Expand camera clicked image", TIMEOUT, DriverManager.getMobileDriver());
	        }
			
		} catch (Exception e) {
			// camera icon  dialog not shown → safe to ignore
			}
	}

	//This method help user to upload image
	public void uploadFile() {
		try {
			
			
			
			

			// Continue with normal upload flow
			clickCustom(uploadDocumentBtn, "Upload Document Button", TIMEOUT, DriverManager.getMobileDriver());
			handlePermissionsIfPresent();
			clickCustom(galaryIcon, "Gallery Icon Option", TIMEOUT, DriverManager.getMobileDriver());
			openCameraIcon();
			
			clickCustom(firstImage, "First Image", TIMEOUT, DriverManager.getMobileDriver());
		} catch (Exception e) {
			System.out.println("Exception while uploading file: " + e.getMessage());
		}
	}

	public void clickPricecatalogFieldInPreview() {
		try {
			clickCustom(pricecatalogFieldInPreview, "Add icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "pricecatalogFieldInPreview clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click pricecatalogFieldInPreview", e);
			throw e;
		}
	}

	public void clickSalesPriceItemRadioBtn() {
		try {
			clickCustom(salesItemRadioBtn, "salesItemRadioBtn", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "salesItemRadioBtn clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click salesItemRadioBtn", e);
			throw e;
		}
	}

	public void clickPurchasePriceItemRadioBtn() {
		try {
			clickCustom(purchaseItemRadioBtn, "purchaseItemRadioBtn", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "purchaseItemRadioBtn clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click purchaseItemRadioBtn", e);
			throw e;
		}
	}

	public void clickTaxInclusiveItemRadioBtn() {
		try {
			clickCustom(taxInclusiveRadioBtn, "taxInclusiveRadioBtn", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "taxInclusiveRadioBtn clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click taxInclusiveRadioBtn", e);
			throw e;
		}
	}

	public void deletuploadedProductImage() {
		try {
			clickCustom(imageDeleteIcon, "imageDeleteicon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "imageDeleteicon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click imageDeleteicon", e);
			throw e;
		}
	}
	
	public void clickOnYesIconOnImageDelete() {
		try {
			clickCustom(yesBtnOnImageDelete, "yesBtnOnImageDelete", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "imageDeleteicon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click imageDeleteicon", e);
			throw e;
		}
	}

	public void clickProductActiveRadioButton() {
		try {
			clickCustom(activeRadioButton, "ActiveRadioButton", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "ActiveRadioButton clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click ActiveRadioButton", e);
			throw e;
		}
	}

	public void clickProductAddIcon() {
		try {
			clickCustom(productCreationAddIcon, "Add icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "product add icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click add icon", e);
			throw e;
		}
	}

	public String getProductnameHeader(String PlatformType) {
		if (PlatformType.equalsIgnoreCase("android")) {
			try {
				String productnameheadertext = getAttributeValue(productNameHeader, DriverManager.getMobileDriver(),
						TIMEOUT, "text");
				return productnameheadertext;
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product code element is not found");
				return null;

			}

		}

		else {
			try {
				String productnameheadertext = getAttributeValue(productNameHeader, DriverManager.getMobileDriver(),
						TIMEOUT, "label");
				return productnameheadertext;
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product code element is not found");
				return null;
			}
		}
	}

	public String getDuplicateProductCodeErrorMsg() {

		try {
			String duplicateErrorMsg = getAttributeValue(productCodeErrormsg, DriverManager.getMobileDriver(), TIMEOUT,
					"text");
			return duplicateErrorMsg;
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product code element is not found");
			return null;

		}

	}

	public String getUnitPriceAndMRPValidationErrorMsg() {

		try {
			String unitPriceAndMRPValidationErrormsg = getAttributeValue(unitPriceAndMRPValidationErrormsgEle,
					DriverManager.getMobileDriver(), TIMEOUT, "text");
			return unitPriceAndMRPValidationErrormsg;
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product code element is not found");
			return null;

		}

	}

	public String getProductCodeInPreview() {

		try {
			String productnameheadertext = getAttributeValue(productCodeTextField, DriverManager.getMobileDriver(),
					TIMEOUT, "text");
			return productnameheadertext;
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product code element is not found");
			return null;

		}

	}

	public String getProductCategoryNameInPreview() {

		try {
			String productnameheadertext = getAttributeValue(selectCategoryDropdown_Value,
					DriverManager.getMobileDriver(), TIMEOUT, "text");
			return productnameheadertext;
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product code element is not found");
			return null;

		}

	}

	public String fetchproductPriceInPreview() {
		try {

			scrollByText("Unit Price", DriverManager.getMobileDriver(), BaseTest.platformType);
			String price = getAttributeValue(unitPriceTextField, DriverManager.getMobileDriver(), TIMEOUT, "text");

			// remove everything except number
			String amount = price.replaceAll("[^0-9.]", "").replace(".00", "").trim();
			// Remove "Invoice# " prefix if present
			//String cleanedPrice = price.replace(",", "").replace(".00", "").trim();

			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "PurchaseInvoice price fetched successfully: " + amount);
			return amount;
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Invoice price fetching failed", e);
			return null;
		}
	}

	public String fetchproductPriceInPreviewforOtherCatalog() {
		try {

			// scrollByText("Unit Price", DriverManager.getMobileDriver(),
			// BaseTest.platformType);
			String price = getAttributeValue(unitPriceTextField, DriverManager.getMobileDriver(), TIMEOUT, "text");

			// remove everything except number
			String amount = price.replaceAll("[^0-9.]", "");
			// Remove "Invoice# " prefix if present
			String cleanedPrice = amount.replace(".00", "").trim();

			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "PurchaseInvoice price fetched successfully: " + amount);
			return cleanedPrice;
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Invoice price fetching failed", e);
			return null;
		}
	}

	public String fetchproductMRPPriceInPreview() {
		try {

			// scrollByText("Unit Price", DriverManager.getMobileDriver(),
			// BaseTest.platformType);
			String price = getAttributeValue(maximumRetailPrice, DriverManager.getMobileDriver(), TIMEOUT, "text");

			// remove everything except number
			String amount = price.replaceAll("[^0-9.]", "");
			// Remove "Invoice# " prefix if present
			String cleanedPrice = amount.replace(".00", "").trim();

			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "PurchaseInvoice price fetched successfully: " + amount);
			return cleanedPrice;
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Invoice price fetching failed", e);
			return null;
		}
	}

	public String fetchproductMSPPriceInPreview() {
		try {

			// scrollByText("Unit Price", DriverManager.getMobileDriver(),
			// BaseTest.platformType);
			String price = getAttributeValue(minimumSellingPrice, DriverManager.getMobileDriver(), TIMEOUT, "text");

			// remove everything except number
			String amount = price.replaceAll("[^0-9.]", "");
			// Remove "Invoice# " prefix if present
			String cleanedPrice = amount.replace(".00", "").trim();

			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "PurchaseInvoice price fetched successfully: " + amount);
			return cleanedPrice;
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Invoice price fetching failed", e);
			return null;
		}
	}

	public void enterProductNameIntoProductNameTextField(String productname) {
		try {
			sendKeys(productNameTextField, "productname field", productname, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "product name entered into  product name text field");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter product name into text field", e);
			throw e;
		}
	}

	public String getProductcodeHeader(String PlatformType) {
		if (PlatformType.equalsIgnoreCase("android")) {
			try {

				String productcodeheadertext = getAttributeValue(productCodeHeader, DriverManager.getMobileDriver(),
						TIMEOUT, "text");
				return productcodeheadertext;
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product code element is not found");
				return null;
			}
		} else {
			try {

				String productcodeheadertext = getAttributeValue(productCodeHeader, DriverManager.getMobileDriver(),
						TIMEOUT, "label");
				return productcodeheadertext;
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product code element is not found");
				return null;
			}
		}
	}

	public void enterProductCodeIntoProductcodeTextField(String productcode) {
		try {
			sendKeys(productCodeTextField, "productcode field", productcode, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "product code entered into  product code text field");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter product code into text field", e);
			throw e;
		}
	}

	public String getProductDescriptionHeader(String PlatfromType) {

		if (PlatfromType.equalsIgnoreCase("android")) {
			try {

				String productdescheadertext = getAttributeValue(productDescriptioncHeader, DriverManager.getMobileDriver(),
						TIMEOUT, "text");
				return productdescheadertext;
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter product code into text field", e);
				throw e;
			}
		} else {
			try {

				String productdescheadertext = getAttributeValue(productDescriptioncHeader, DriverManager.getMobileDriver(),
						TIMEOUT, "text");
				return productdescheadertext;
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter product code into text field", e);
				throw e;
			}
		}
	}

	public void enterProductDescriptionIntoProductDescriptionTextField(String productDescription) {
		try {
			sendKeys(productDescriptionTextField, "productdescription field", productDescription, TIMEOUT,
					DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "product description entered into  product code text field");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter product description into text field", e);
			throw e;
		}
	}
	
    //Modified by Vivek on 23/12/25
	public void enterProductPriceIntoProductPriceTextField(int unitprice) {
		try {
			scrollToElementByText("Tax Group", DriverManager.getMobileDriver());
			String up = String.valueOf(unitprice);
			// clickCustom(unitpricetextfield, "unitpricetextfield", timeout,
			// DriverManager.getMobileDriver());
			unitPriceTextField.clear();
			// clickCustom(unitpricetextfield, "unitpricetextfield", timeout,
			// DriverManager.getMobileDriver());
			sendKeys(unitPriceTextField, "unitprice field", up, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "unit price entered into  unit price text field");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter product code into text field", e);
			throw e;
		}
	}

	public void enterProductMRPPriceIntoProductPriceTextField(int unitprice) {
		try {
			String up = String.valueOf(unitprice);
			// clickCustom(maximumRetailPrice, "maximumRetailPrice", timeout,
			// DriverManager.getMobileDriver());
			maximumRetailPrice.clear();
			// clickCustom(maximumRetailPrice, "maximumRetailPrice", timeout,
			// DriverManager.getMobileDriver());
			sendKeys(maximumRetailPrice, "maximumRetailPrice", up, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "MRP price entered into  unit price text field");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter product code into text field", e);
			throw e;
		}
	}

	public void enterProductMSPPriceIntoProductPriceTextField(int unitprice) {
		try {
			String up = String.valueOf(unitprice);
			// clickCustom(minimumSellingPrice, "minimumSellingPrice", timeout,
			// DriverManager.getMobileDriver());
			minimumSellingPrice.clear();
			// clickCustom(minimumSellingPrice, "minimumSellingPrice", timeout,
			// DriverManager.getMobileDriver());
			sendKeys(minimumSellingPrice, "minimumSellingPrice", up, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "MSP price entered into  unit price text field");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter product code into text field", e);
			throw e;
		}
	}

	public void clickProductPricingSection(String PlatformType) {
		if (PlatformType.equalsIgnoreCase("android")) {

			try {
				clickCustom(pricingSectionIcon, "pricing section", TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(ProductCreationPage.class)
						.info(CLASS_NAME + "-" + "pricing section clicked successfully");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click add icon", e);
				throw e;
			}
		} else {
			try {

				gap_Section.click();
				clickCustom(pricingSectionIcon, "pricing section", TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(ProductCreationPage.class)
						.info(CLASS_NAME + "-" + "pricing section clicked successfully");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click add icon", e);
				throw e;
			}

		}

	}

	public void clickProductPricingSection1(String PlatformType) {
		if (PlatformType.equalsIgnoreCase("android")) {

			try {
				clickCustom(pricingSectionIcon, "pricing section", TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(ProductCreationPage.class)
						.info(CLASS_NAME + "-" + "pricing section clicked successfully");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click add icon", e);
				throw e;
			}
		} else {
			try {

				// GAPSection.click();
				clickCustom(pricingSectionIcon, "pricing section", TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(ProductCreationPage.class)
						.info(CLASS_NAME + "-" + "pricing section clicked successfully");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click add icon", e);
				throw e;
			}

		}

	}

	public void clickProductCategoryDropdown() {
		try {
			clickCustom(categoryDropdown, "Category Dropdown", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "Category Dropdown clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click Category Dropdown", e);
			throw e;
		}
	}

	public void clickProductUnitDropdown() {
		try {
			//scrollByText("Unit", DriverManager.getMobileDriver(), BaseTest.platform);
			clickCustom(unitDropdown, "unitDropdown", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCreationPage.class).info(CLASS_NAME + "-" + "unit Dropdown clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click unit Dropdown", e);
			throw e;
		}
	}

	public void clickProductTaxGroupDropdown() {
		try {
			clickCustom(taxGroupDropdown, "taxGroupDropdown", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "tax group Dropdown clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click tax group Dropdown", e);
			throw e;
		}
	}

	public void enterdataintoprocurementMethodDropDownSearchBar(String dropdownOption) {
		try {
			sendKeys(procurementMethodDropDownSearchBar, "productdescription field", dropdownOption, TIMEOUT,
					DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "product description entered into  product code text field");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter product description into text field", e);
			throw e;
		}
	}

	public void enterDataIntoProducttypeSearchBar(String dropdownOption) {
		try {
			sendKeys(producttypeSearcBar, "producttype dropdown field", dropdownOption, TIMEOUT,
					DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "product description entered into  product code text field");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter product description into text field", e);
			throw e;
		}
	}

	public void clickNonAllowNegativeStockRadioBtn() {
		try {
			clickCustom(nonAllowNegativeStockRadioBtn, "nonAllowNegativeStockRadioBtn", TIMEOUT,
					DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "nonAllowNegativeStockRadioBtn clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click nonAllowNegativeStockRadioBtn", e);
			throw e;
		}
	}

	/*
	 * public void enterDropdownOptionIntoSearchiconField(String dropdownOptionName)
	 * { try { sendKeys(StatesearchIocn, "searchbar", dropdownOptionName, timeout,
	 * DriverManager.getMobileDriver());
	 * BaseTest.getLogger(InvoiceBillingPage.class).
	 * info("dropdownOptionName value entered successful");
	 * 
	 * } catch (Exception e) {
	 * BaseTest.getErrorLogger().error("failed to enter dropdownOptionName ",e); } }
	 * 
	 * public void selectCatAndDropdownOption(String stateName) {
	 * 
	 * try { //scrollToElementByText(stateName, DriverManager.getMobileDriver()); By
	 * productLocator = By.xpath("//android.widget.TextView[@text='" + stateName +
	 * "']");
	 * //waitForElementVisibility(DriverManager.getMobileDriver().findElement(By.
	 * xpath("//android.widget.TextView[@text='"+productName+"']")), timeout,
	 * DriverManager.getMobileDriver());
	 * waitForElementVisibility(DriverManager.getMobileDriver().findElement(
	 * productLocator), timeout, DriverManager.getMobileDriver()); WebElement ele =
	 * DriverManager.getMobileDriver().findElement(productLocator); clickCustom(ele,
	 * "State", timeout, DriverManager.getMobileDriver());
	 * BaseTest.getLogger(InvoiceBillingPage.class).
	 * info("State Selected from the dropdown successfully"); } catch (Exception e)
	 * { BaseTest.getErrorLogger().error("Failed to select state '" + stateName +
	 * "' from the dropdown", e);
	 * 
	 * } }
	 */
	/*
	 * public void selectCategoryDropdownoption(String categoryOption) {
	 * scrollToElementByText(categoryOption, DriverManager.getMobileDriver());
	 * waitForElementVisibility(DriverManager.getMobileDriver().findElement(AppiumBy
	 * .xpath("//android.widget.TextView[@text='"+categoryOption+"']")), timeout,
	 * DriverManager.getMobileDriver()); WebElement ele =
	 * DriverManager.getMobileDriver().findElement(AppiumBy.xpath(
	 * "//android.widget.TextView[@text='"+categoryOption+"']")); clickCustom(ele,
	 * "category option", timeout, DriverManager.getMobileDriver()); }
	 */

	public void clickProductBrandDropdown() {
		try {
			clickCustom(brandDropdown, "Brand Dropdown", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCreationPage.class).info(CLASS_NAME + "-" + "Brand Dropdown clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click Brand Dropdown", e);
			throw e;
		}
	}

	/*
	 * public void selectBrandDropdownoption(String BrandOption) {
	 * scrollToElementByText(BrandOption, DriverManager.getMobileDriver());
	 * waitForElementVisibility(DriverManager.getMobileDriver().findElement(AppiumBy
	 * .xpath("//android.widget.TextView[@text='"+BrandOption+"']")), timeout,
	 * DriverManager.getMobileDriver()); WebElement ele =
	 * DriverManager.getMobileDriver().findElement(AppiumBy.xpath(
	 * "//android.widget.TextView[@text='"+BrandOption+"']")); clickCustom(ele,
	 * "Brand option", timeout, DriverManager.getMobileDriver()); }
	 */

	public void clickProductDepartmentDropdown() {
		try {
			clickCustom(departmentDropdown, "Department Dropdown", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "Department Dropdown clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click Department Dropdown", e);
			throw e;
		}
	}

	/*
	 * public void selectDepartmentDropdownoption(String DepartmentOption) {
	 * scrollToElementByText(DepartmentOption, DriverManager.getMobileDriver());
	 * waitForElementVisibility(DriverManager.getMobileDriver().findElement(AppiumBy
	 * .xpath("//android.widget.TextView[@text='"+DepartmentOption+"']")), timeout,
	 * DriverManager.getMobileDriver()); WebElement ele =
	 * DriverManager.getMobileDriver().findElement(AppiumBy.xpath(
	 * "//android.widget.TextView[@text='"+DepartmentOption+"']")); clickCustom(ele,
	 * "Department option", timeout, DriverManager.getMobileDriver()); }
	 */

	public void enterDataIntoDescriptionField(String description) {
		try {
			sendKeys(productDescriptionTextField, "description", description, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCategoryCreationPage.class)
					.info(CLASS_NAME + "-" + "description value entered successful");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter description value", e);
			throw e;
		}
	}

	public void clickAttributeSection(String PlatformType) {
		if (PlatformType.equalsIgnoreCase("android")) {
			try {
				clickCustom(attributeSection, "AttributeSection", TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(ProductCreationPage.class)
						.info(CLASS_NAME + "-" + "AttributeSection clicked successfully");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click AttributeSection", e);
				throw e;
			}
		} else {
			try {
				gap_Section.click();
				clickCustom(attributeSection, "AttributeSection", TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(ProductCreationPage.class)
						.info(CLASS_NAME + "-" + "AttributeSection clicked successfully");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click AttributeSection", e);
				throw e;
			}
		}
	}

	public String getProcurementmethodHeader(String platform) {

		if (platform.equalsIgnoreCase("android")) {

			String procurementmethodheadertext = getAttributeValue(procurementMethodHeader,
					DriverManager.getMobileDriver(), TIMEOUT, "text");
			return procurementmethodheadertext;
		} else {

			String procurementmethodheadertext = getAttributeValue(procurementMethodHeader,
					DriverManager.getMobileDriver(), TIMEOUT, "name");
			return procurementmethodheadertext;
		}
	}

	public String getmanageByHeader(String PlatformType) {
		if (PlatformType.equalsIgnoreCase("android")) {
			try {
				String manageByheadertext = getAttributeValue(manageByHeader, DriverManager.getMobileDriver(), TIMEOUT,
						"text");
				return manageByheadertext;
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click AttributeSection", e);
				throw e;
			}

		} else {
			try {
				String manageByheadertext = getAttributeValue(manageByHeader, DriverManager.getMobileDriver(), TIMEOUT,
						"name");
				return manageByheadertext;
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click AttributeSection", e);
				throw e;
			}
		}
	}

	public void clickprocurementMethodDropdown() {
		try {
			clickCustom(procurementMethodDropdown, "procurementMethod", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "procurementMethod clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click procurementMethod", e);
			throw e;
		}
	}

	public void selectProcurementMethodDropdownoption(String ProcurementMethod, String platform) {
		if (platform.equalsIgnoreCase("android")) {

			scrollToElementByText(ProcurementMethod, DriverManager.getMobileDriver());
			waitForElementVisibility(
					DriverManager.getMobileDriver().findElement(
							AppiumBy.xpath("//android.widget.TextView[@text='" + ProcurementMethod + "']")),
					TIMEOUT, DriverManager.getMobileDriver());
			WebElement ele = DriverManager.getMobileDriver()
					.findElement(AppiumBy.xpath("//android.widget.TextView[@text='" + ProcurementMethod + "']"));
			clickCustom(ele, "ProcurementMethod option", TIMEOUT, DriverManager.getMobileDriver());
		} else {
			WebElement ele = DriverManager.getMobileDriver()
					.findElement(AppiumBy.xpath("//XCUIElementTypeStaticText[@name='" + ProcurementMethod + "']"));
			clickCustom(ele, "ProcurementMethod option", TIMEOUT, DriverManager.getMobileDriver());
		}
	}

	public void selectProdutType(String ProcurementMethod) {
		WebElement ele = DriverManager.getMobileDriver()
				.findElement(AppiumBy.xpath("//XCUIElementTypeStaticText[@name='" + ProcurementMethod + "']"));
		clickCustom(ele, "ProductType option", TIMEOUT, DriverManager.getMobileDriver());

	}

	public void clickManageByDropdown() {
		try {
			clickCustom(manageByDropdown, "ManageBy", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCreationPage.class).info(CLASS_NAME + "-" + "ManageBy clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click ManageBy", e);
			throw e;
		}
	}

	public void selectManageByDropdownoption(String ManageBy) {
		scrollToElementByText(ManageBy, DriverManager.getMobileDriver());
		waitForElementVisibility(
				DriverManager.getMobileDriver()
						.findElement(AppiumBy.xpath("//android.widget.TextView[@text='" + ManageBy + "']")),
				TIMEOUT, DriverManager.getMobileDriver());
		WebElement ele = DriverManager.getMobileDriver()
				.findElement(AppiumBy.xpath("//android.widget.TextView[@text='" + ManageBy + "']"));
		clickCustom(ele, "ProcurementMethod option", TIMEOUT, DriverManager.getMobileDriver());
	}

	public void clickSelectModifierBtn() {
		try {
			clickCustom(selectModifierBtn, "SelectmodifierBtn", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "SelectmodifierBtn  clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to SelectmodifierBtn", e);
			throw e;
		}
	}

	public void clickonModifierProductRadioBtn(String productname, String platform) {
		if (platform.equalsIgnoreCase("android")) {
			try {
				clickCustom(modifierProductRadioBtn, "ModifierProductRadioBtn", TIMEOUT,
						DriverManager.getMobileDriver());
				BaseTest.getLogger(ProductCreationPage.class)
						.info(CLASS_NAME + "-" + "ModifierProductRadioBtn  clicked successfully");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to ModifierProductRadioBtn", e);
				throw e;
			}
		} else {
			try {
				WebElement modifierProductRadioBtn = DriverManager.getMobileDriver()
						.findElement(By.xpath("//XCUIElementTypeStaticText[@name='" + productname
								+ "']/following-sibling::XCUIElementTypeButton[@name=\"trialCheckbox unchecked\"]"));
				clickCustom(modifierProductRadioBtn, "ModifierProductRadioBtn", TIMEOUT,
						DriverManager.getMobileDriver());
				BaseTest.getLogger(ProductCreationPage.class)
						.info(CLASS_NAME + "-" + "ModifierProductRadioBtn  clicked successfully");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to ModifierProductRadioBtn", e);
				throw e;
			}

		}
	}

	public void clickonModifierProductRadioBtnBasedOnProductname(String productName) {
		waitForElementVisibility(
				DriverManager.getMobileDriver().findElement(By.xpath("//android.widget.TextView[@text='" + productName
						+ "']/ancestor::android.widget.LinearLayout[@resource-id='cloud.effiasoft.justbillingstd:id/llCard']//android.widget.CheckBox']")),
				TIMEOUT, DriverManager.getMobileDriver());
		WebElement ele = DriverManager.getMobileDriver().findElement(By.xpath("//android.widget.TextView[@text='"
				+ productName
				+ "']/ancestor::android.widget.LinearLayout[@resource-id='cloud.effiasoft.justbillingstd:id/llCard']//android.widget.CheckBox"));
		try {
			clickCustom(ele, "ModifierProductRadioBtn", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "ModifierProductRadioBtn  clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to ModifierProductRadioBtn", e);
			throw e;
		}
	}

	public void clickonModifierProductSaveBtn() {
		try {
			clickCustom(modifierProductSaveBtnEle, "ModifierProductSaveBtn", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "ModifierProductSaveBtn  clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to ModifierProductSaveBtn", e);
			throw e;
		}
	}
	
	
	//Created By Debasish on 08/04/2026
	public void clickonpopupOkBtn() {
		try {
			clickCustom(yesBtnOnImageDelete, "popup Ok Button", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "popup Ok Button  clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to popup Ok Button", e);
			throw e;
		}
	}
	
	
	
	
	

	public void clickPriceCatalogDropdown() {
		try {
			// priceCatelogSec.click();
			scrollToElementByText("Tax Group", DriverManager.getMobileDriver());
			clickCustom(priceCatelogSec, "PricecatalogDropdown", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "PricecatalogDropdown clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click PricecatalogDropdown", e);
			throw e;
		}
	}

	public void clickDiscountDropdown() {
		try {
			// priceCatelogSec.click();
			clickCustom(discountNameDropdown, "discountNameDropdown", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "discountNameDropdown clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click discountNameDropdown", e);
			throw e;
		}
	}

	public void clickFixedPriceCheckBox() {
		try {
			// priceCatelogSec.click();
			clickCustom(fixedPriceCheckBox, "fixedPriceCheckBox", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "fixedPriceCheckBox clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click fixedPriceCheckBox", e);
			throw e;
		}
	}

	public void clickOnPriceCatelogSearchbar() {
		try {
			clickCustom(priceCatalogSearchField, "PricecatalogDropdown", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "PricecatalogDropdown clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click PricecatalogDropdown", e);
			throw e;
		}
	}

	public void enterPriceCatalogntoSearchiconField(String pricecatalogName) {
		try {

			sendKeys(priceCatalogSearchField, "searchbar", pricecatalogName, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "pricecatalogName value entered successful");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter pricecatalogName ", e);
			throw e;
		}
	}

	public void selectDropdownOption(String selectCategoryDropdown, String PlatformType) {
		if (PlatformType.equalsIgnoreCase("android")) {

			try {

				clickCustom(selectCategoryDropdown_Value, "pricecatalog", TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(ProductCreationPage.class)
						.info(CLASS_NAME + "-" + "pricecatalog Selected from the dropdown successfully");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to select pricecatalog '"
						+ selectCategoryDropdown + "' from the dropdown", e);
				throw e;
			}
		}

		else {
			try {
				By productLocator = By.xpath("//XCUIElementTypeStaticText[@name='" + selectCategoryDropdown + "']");

				waitForElementVisibility(DriverManager.getMobileDriver().findElement(productLocator), TIMEOUT,
						DriverManager.getMobileDriver());
				WebElement ele = DriverManager.getMobileDriver().findElement(productLocator);
				clickCustom(ele, "pricecatalog", TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(ProductCreationPage.class)
						.info(CLASS_NAME + "-" + "pricecatalog Selected from the dropdown successfully");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to select pricecatalog '"
						+ selectCategoryDropdown + "' from the dropdown", e);
				throw e;

			}
		}
	}

	public void selectPriceCatalogDropdownoption(String pricecatalog) {
		scrollToElementByText(pricecatalog, DriverManager.getMobileDriver());
		waitForElementVisibility(
				DriverManager.getMobileDriver()
						.findElement(AppiumBy.xpath("//android.widget.TextView[@text='" + pricecatalog + "']")),
				TIMEOUT, DriverManager.getMobileDriver());
		WebElement ele = DriverManager.getMobileDriver()
				.findElement(AppiumBy.xpath("//android.widget.TextView[@text='" + pricecatalog + "']"));
		clickCustom(ele, "ProcurementMethod option", TIMEOUT, DriverManager.getMobileDriver());
	}

	public void newproductCreationWithMandatoryDetails(String productname, String productcode, String categoryName,
			int unitprice) {

		try {
			clickProductAddIcon();

			String productnameheadertext = getProductnameHeader(BaseTest.platformType);
			Assert.assertEquals(productnameheadertext, "Product Name");
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "product name validation happen successfully");

			enterProductNameIntoProductNameTextField(productname);

			String productcodeheadertext = getProductcodeHeader(BaseTest.platformType);
			Assert.assertEquals(productcodeheadertext, "Product Code");
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "product name validation happen successfully");

			enterProductCodeIntoProductcodeTextField(productcode);

			clickProductCategoryDropdown();
			// selectCategoryDropdownoption(categoryoption);
			enterPriceCatalogntoSearchiconField(categoryName);
			selectDropdownOption(categoryName, BaseTest.platformType);

			clickProductPricingSection(BaseTest.platformType);

			enterProductPriceIntoProductPriceTextField(unitprice);

			// Assert.fail();
			// BaseTest.getErrorLogger().error("Assertion fail");

			clickOnSaveIcon();

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product not created", e);
			throw e;
		}

	}
	
	
	//Created By Debasish on 02/01/2026
	public void newproductCreationWithMandatoryDetailsAndzeroPrice(String productname, String productcode, String categoryName) {

		try {
			clickProductAddIcon();

			String productnameheadertext = getProductnameHeader(BaseTest.platformType);
			Assert.assertEquals(productnameheadertext, "Product Name");
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "product name validation happen successfully");

			enterProductNameIntoProductNameTextField(productname);

			String productcodeheadertext = getProductcodeHeader(BaseTest.platformType);
			Assert.assertEquals(productcodeheadertext, "Product Code");
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "product name validation happen successfully");

			enterProductCodeIntoProductcodeTextField(productcode);

			clickProductCategoryDropdown();
			// selectCategoryDropdownoption(categoryoption);
			enterPriceCatalogntoSearchiconField(categoryName);
			selectDropdownOption(categoryName, BaseTest.platformType);


			clickOnSaveIcon();

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product not created", e);
			throw e;
		}

	}
	

	public void newproductCreationWithMandatoryDetails_ForOder(String productname, String productcode,
			String categoryName, int unitprice) {

		try {

			String productnameheadertext = getProductnameHeader(BaseTest.platformType);
			Assert.assertEquals(productnameheadertext, "Product Name");
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "product name validation happen successfully");

			enterProductNameIntoProductNameTextField(productname);

			String productcodeheadertext = getProductcodeHeader(BaseTest.platformType);
			Assert.assertEquals(productcodeheadertext, "Product Code");
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "product name validation happen successfully");

			enterProductCodeIntoProductcodeTextField(productcode);

			clickProductCategoryDropdown();
			// selectCategoryDropdownoption(categoryoption);
			enterPriceCatalogntoSearchiconField(categoryName);
			selectDropdownOption(categoryName, BaseTest.platformType);

			clickProductPricingSection(BaseTest.platformType);

			enterProductPriceIntoProductPriceTextField(unitprice);

			// Assert.fail();
			// BaseTest.getErrorLogger().error("Assertion fail");

			clickOnSaveIconOrder();

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product not created", e);
			throw e;
		}

	}

	public void newNonAllowNegativeStockProductCreationWithMandatoryDetails(String productname, String productcode,
			String categoryName, int unitprice) {
		try {
			clickProductAddIcon();

			String productnameheadertext = getProductnameHeader(BaseTest.platform);
			Assert.assertEquals(productnameheadertext, "Product Name");
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "product name validation happen successfully");

			enterProductNameIntoProductNameTextField(productname);

			String productcodeheadertext = getProductcodeHeader(BaseTest.platform);
			Assert.assertEquals(productcodeheadertext, "Product Code");
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "product name validation happen successfully");

			enterProductCodeIntoProductcodeTextField(productcode);

			clickProductCategoryDropdown();
			// selectCategoryDropdownoption(categoryoption);
			enterPriceCatalogntoSearchiconField(categoryName);
			selectDropdownOption(categoryName, BaseTest.platform);

			clickAttributeSection(BaseTest.platform);
			scrollToElementByText("Procurement Method", DriverManager.getMobileDriver());
			clickNonAllowNegativeStockRadioBtn();

			clickProductPricingSection(BaseTest.platform);

			enterProductPriceIntoProductPriceTextField(unitprice);

			// Assert.fail();
			// BaseTest.getErrorLogger().error("Assertion fail");

			clickOnSaveIcon();

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product not created", e);
			throw e;
		}

	}

	public void newproductCreationWithMandatoryDetailsWithDepartment(String productname, String productcode,
			String categoryName, String Department, int unitprice) {
		try {
			clickProductAddIcon();

			String productnameheadertext = getProductnameHeader(BaseTest.platform);
			Assert.assertEquals(productnameheadertext, "Product Name");
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "product name validation happen successfully");

			enterProductNameIntoProductNameTextField(productname);

			String productcodeheadertext = getProductcodeHeader(BaseTest.platform);
			Assert.assertEquals(productcodeheadertext, "Product Code");
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "product name validation happen successfully");

			enterProductCodeIntoProductcodeTextField(productcode);

			clickProductCategoryDropdown();
			// selectCategoryDropdownoption(categoryoption);
			enterPriceCatalogntoSearchiconField(categoryName);
			selectDropdownOption(categoryName, BaseTest.platform);

			scrollToElementByAccessibilityId("Product Description", DriverManager.getMobileDriver());
			clickProductDepartmentDropdown();
			// selectDepartmentDropdownoption(departmentoption);
			enterPriceCatalogntoSearchiconField(Department);
			selectDropdownOption(Department, BaseTest.platform);

			clickProductPricingSection(BaseTest.platform);

			enterProductPriceIntoProductPriceTextField(unitprice);

			clickOnSaveIcon();

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product not created", e);
			throw e;
		}
	}

	public void clickOnSearchedPriceCatelog(String PriceCatelog, String PlatformType) {
		if (PlatformType.equalsIgnoreCase("android")) {
			try {
				By PriceCatelogLocator = By.xpath("//android.widget.TextView[@text='" + PriceCatelog + "']");
				waitForElementVisibility(DriverManager.getMobileDriver().findElement(PriceCatelogLocator), TIMEOUT,
						DriverManager.getMobileDriver());
				WebElement ele = DriverManager.getMobileDriver().findElement(PriceCatelogLocator);
				clickCustom(ele, "Price catelog", TIMEOUT, DriverManager.getMobileDriver());

			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter pricecatalogName ", e);
				throw e;
			}

		}

		else {
			try {
				By PriceCatelogLocator = By.xpath("//XCUIElementTypeStaticText[@name='" + PriceCatelog + "']");
				waitForElementVisibility(DriverManager.getMobileDriver().findElement(PriceCatelogLocator), TIMEOUT,
						DriverManager.getMobileDriver());
				WebElement ele = DriverManager.getMobileDriver().findElement(PriceCatelogLocator);
				clickCustom(ele, "Price catelog", TIMEOUT, DriverManager.getMobileDriver());

			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter pricecatalogName ", e);
				throw e;
			}
		}
	}

	public void productCreationWithMandatoryDetailsWithPurchasePrice(String productname, String productcode,
			int unitprice, String pricecatalogName) {
		try {
			clickProductAddIcon();

			String productnameheadertext = getProductnameHeader(BaseTest.platformType);
			Assert.assertEquals(productnameheadertext, "Product Name");
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "product name validation happen successfully");

			enterProductNameIntoProductNameTextField(productname);

			String productcodeheadertext = getProductcodeHeader(BaseTest.platformType);
			Assert.assertEquals(productcodeheadertext, "Product Code");
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "product name validation happen successfully");

			enterProductCodeIntoProductcodeTextField(productcode);

			clickProductPricingSection(BaseTest.platformType);

			clickPriceCatalogDropdown();
			clickOnPriceCatelogSearchbar();
			enterPriceCatalogntoSearchiconField(pricecatalogName);
			clickOnSearchedPriceCatelog(pricecatalogName, BaseTest.platformType);

			enterProductPriceIntoProductPriceTextField(unitprice);

			clickOnSaveIcon();

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product not created", e);
			throw e;
		}
	}

	public void clickOnSaveIcon() {
		clickCustom(saveButton, "save icon", TIMEOUT, DriverManager.getMobileDriver());
		BaseTest.getLogger(ProductCreationPage.class).info(CLASS_NAME + "-" + "save icon clicked successfully");
	}

	public void clickOnSaveIconOrder() {
		clickCustom(saveButtonOrderProduct, "save icon", TIMEOUT, DriverManager.getMobileDriver());
		BaseTest.getLogger(ProductCreationPage.class).info(CLASS_NAME + "-" + "save icon clicked successfully");
	}

	public void clickOnVariantSaveIcon() {
		clickCustom(variantSaveButton, "variant save icon", TIMEOUT, DriverManager.getMobileDriver());
		BaseTest.getLogger(ProductCreationPage.class).info(CLASS_NAME + "-" + "variant save icon clicked successfully");
	}

	public void clickOnPricecatalogSaveIcon() {
		clickCustom(saveIcon, "save icon", TIMEOUT, DriverManager.getMobileDriver());
		BaseTest.getLogger(ProductCreationPage.class).info(CLASS_NAME + "-" + "save icon clicked successfully");
	}

	/**
	 * 
	 * @param productname       pass productname as 1st argument
	 * @param productcode       pass productname as 2nd argument
	 * @param unitprice         pass unit price as 3rd argument
	 * @param categoryoption    pass categoryoption as 4th argument
	 * @param brandoption       pass brandoption as 5th argument
	 * @param departmentoption  pass departmentoption as 6th argument
	 * @param descriptionoption pass description as 7th argument
	 * @param procurementoption pass procurementoption as 8th argument
	 * @param manageByoption    pass manageByoption as 9th argument
	 */

	public void productCreationWithAllDetails(String productname, String productcode, int unitprice,
			String categoryoption, String brandoption, String departmentoption, String description,
			String Salespricecatalog, String purchasePriceCatalog, String SpecialOfferPriceCatalog, int MRP, int MSP) {
		clickProductAddIcon();

		uploadFile();
		String productnameheadertext = getProductnameHeader(BaseTest.platformType);
		Assert.assertEquals(productnameheadertext, "Product Name");
		BaseTest.getLogger(ProductCreationPage.class)
				.info(CLASS_NAME + "-" + "product name validation happen successfully");

		enterProductNameIntoProductNameTextField(productname);

		String productcodeheadertext = getProductcodeHeader(BaseTest.platformType);
		Assert.assertEquals(productcodeheadertext, "Product Code");
		BaseTest.getLogger(ProductCreationPage.class)
				.info(CLASS_NAME + "-" + "product name validation happen successfully");

		enterProductCodeIntoProductcodeTextField(productcode);

		clickProductCategoryDropdown();
		// selectCategoryDropdownoption(categoryoption);
		enterPriceCatalogntoSearchiconField(categoryoption);
		selectDropdownOption(categoryoption, BaseTest.platformType);

		scrollToElementByAccessibilityId("Product Description", DriverManager.getMobileDriver());
		clickProductBrandDropdown();
		// selectBrandDropdownoption(brandoption);
		enterPriceCatalogntoSearchiconField(brandoption);
		selectDropdownOption(brandoption, BaseTest.platformType);

		clickProductDepartmentDropdown();
		// selectDepartmentDropdownoption(departmentoption);
		enterPriceCatalogntoSearchiconField(departmentoption);
		selectDropdownOption(departmentoption, BaseTest.platformType);

		String productdescgeadertext = getProductDescriptionHeader(BaseTest.platformType);
		Assert.assertEquals(productdescgeadertext, "Product Description");
		BaseTest.getLogger(ProductCreationPage.class)
				.info(CLASS_NAME + "-" + "product description validation happen successfully");

		enterDataIntoDescriptionField(description);

		clickAttributeSection(BaseTest.platformType);

		// scrollToElementByText("Procurement Method", DriverManager.getMobileDriver());

		/*
		 * String procurementmethodheadertext=getProcurementmethodHeader();
		 * Assert.assertEquals(procurementmethodheadertext, "Procurement Method");
		 * BaseTest.getLogger(ProductcreationPage.class).
		 * info("procurement method header validation happen successfully");
		 * clickprocurementMethodDropdown();
		 * selectProcurementMethodDropdownoption(procurementoption);
		 */

		// String manageByheadertext=getmanageByHeader();
		// Assert.assertEquals(manageByheadertext, "Manage By");
		// BaseTest.getLogger(ProductcreationPage.class).info("manage By header
		// validation happen successfully");
		// clickManageByDropdown();
		// selectManageByDropdownoption(manageByoption);

		clickProductPricingSection(BaseTest.platformType);

		// enterProductPriceIntoProductPriceTextField(unitprice);

		clickPriceCatalogDropdown();
		// selectPriceCatalogDropdownoption(pricecatalog);
		enterPriceCatalogntoSearchiconField(Salespricecatalog);
		selectDropdownOption(Salespricecatalog, BaseTest.platformType);
		enterProductPriceIntoProductPriceTextField(unitprice);
		// hideKeyboard(DriverManager.getMobileDriver());
		enterProductMRPPriceIntoProductPriceTextField(MRP);
		// hideKeyboard(DriverManager.getMobileDriver());
		enterProductMSPPriceIntoProductPriceTextField(MSP);
		// hideKeyboard(DriverManager.getMobileDriver());

		clickPriceCatalogDropdown();
		enterPriceCatalogntoSearchiconField(SpecialOfferPriceCatalog);
		selectDropdownOption(SpecialOfferPriceCatalog, BaseTest.platformType);
		enterProductPriceIntoProductPriceTextField(unitprice);
		// hideKeyboard(DriverManager.getMobileDriver());
		enterProductMRPPriceIntoProductPriceTextField(MRP);
		// hideKeyboard(DriverManager.getMobileDriver());
		enterProductMSPPriceIntoProductPriceTextField(MSP);
		// hideKeyboard(DriverManager.getMobileDriver());

		clickPriceCatalogDropdown();
		enterPriceCatalogntoSearchiconField(purchasePriceCatalog);
		selectDropdownOption(purchasePriceCatalog, BaseTest.platformType);
		enterProductPriceIntoProductPriceTextField(unitprice);

		clickPriceCatalogDropdown();
		// selectPriceCatalogDropdownoption(pricecatalog);
		enterPriceCatalogntoSearchiconField(Salespricecatalog);
		selectDropdownOption(Salespricecatalog, BaseTest.platformType);
		// scrollToElementByText("Fixed Price", DriverManager.getMobileDriver());
		scrollToElementByAccessibilityId("Fixed Price", DriverManager.getMobileDriver());

		// hideKeyboard(DriverManager.getMobileDriver());

//		clickDiscountDropdown();
//		enterPriceCatalogntoSearchiconField(discount);
//		selectDropdownOption(discount, BaseTest.platformType);

		clickFixedPriceCheckBox();
		clickOnSaveIcon();

	}
	
	
	
	//Created By Debasish on 02/02/2026
	public void createProductWithMSP(String productname,String productcode,String categoryoption,int unitprice,int MSP ) {
		clickProductAddIcon();

		
		String productnameheadertext = getProductnameHeader(BaseTest.platformType);
		Assert.assertEquals(productnameheadertext, "Product Name");
		BaseTest.getLogger(ProductCreationPage.class)
				.info(CLASS_NAME + "-" + "product name validation happen successfully");

		enterProductNameIntoProductNameTextField(productname);

		String productcodeheadertext = getProductcodeHeader(BaseTest.platformType);
		Assert.assertEquals(productcodeheadertext, "Product Code");
		BaseTest.getLogger(ProductCreationPage.class)
				.info(CLASS_NAME + "-" + "product name validation happen successfully");

		enterProductCodeIntoProductcodeTextField(productcode);

		clickProductCategoryDropdown();
		// selectCategoryDropdownoption(categoryoption);
		enterPriceCatalogntoSearchiconField(categoryoption);
		selectDropdownOption(categoryoption, BaseTest.platformType);
		
		clickProductPricingSection(BaseTest.platformType);
		enterProductPriceIntoProductPriceTextField(unitprice);
		
		enterProductMSPPriceIntoProductPriceTextField(MSP);
		
		clickOnSaveIcon();
	}
	
	
	
	public void productCreationWithAllDetailsForInvoice(String productname, String productcode, int unitprice,
			String categoryoption, String brandoption, String departmentoption, String description,
			String Salespricecatalog, String purchasePriceCatalog, String SpecialOfferPriceCatalog, int MRP, int MSP) {
		clickProductAddIcon();

		
		String productnameheadertext = getProductnameHeader(BaseTest.platformType);
		Assert.assertEquals(productnameheadertext, "Product Name");
		BaseTest.getLogger(ProductCreationPage.class)
				.info(CLASS_NAME + "-" + "product name validation happen successfully");

		enterProductNameIntoProductNameTextField(productname);

		String productcodeheadertext = getProductcodeHeader(BaseTest.platformType);
		Assert.assertEquals(productcodeheadertext, "Product Code");
		BaseTest.getLogger(ProductCreationPage.class)
				.info(CLASS_NAME + "-" + "product name validation happen successfully");

		enterProductCodeIntoProductcodeTextField(productcode);

		clickProductCategoryDropdown();
		// selectCategoryDropdownoption(categoryoption);
		enterPriceCatalogntoSearchiconField(categoryoption);
		selectDropdownOption(categoryoption, BaseTest.platformType);

		clickProductBrandDropdown();
		// selectBrandDropdownoption(brandoption);
		enterPriceCatalogntoSearchiconField(brandoption);
		selectDropdownOption(brandoption, BaseTest.platformType);

		scrollToElementByAccessibilityId("Product Description", DriverManager.getMobileDriver());
		clickProductDepartmentDropdown();
		// selectDepartmentDropdownoption(departmentoption);
		enterPriceCatalogntoSearchiconField(departmentoption);
		selectDropdownOption(departmentoption, BaseTest.platformType);

		
		

		clickProductPricingSection(BaseTest.platformType);

		// enterProductPriceIntoProductPriceTextField(unitprice);

		
		enterProductPriceIntoProductPriceTextField(unitprice);
		
		
		clickOnSaveIcon();

	}

	
	

	public void createProductWithDifferentPricecatalogue(String productname, String productcode, int unitprice,
			String categoryoption, String Salespricecatalog, String purchasePriceCatalog,
			String SpecialOfferPriceCatalog) {
		clickProductAddIcon();

		String productnameheadertext = getProductnameHeader(BaseTest.platformType);
		Assert.assertEquals(productnameheadertext, "Product Name");
		BaseTest.getLogger(ProductCreationPage.class)
				.info(CLASS_NAME + "-" + "product name validation happen successfully");

		enterProductNameIntoProductNameTextField(productname);

		String productcodeheadertext = getProductcodeHeader(BaseTest.platformType);
		Assert.assertEquals(productcodeheadertext, "Product Code");
		BaseTest.getLogger(ProductCreationPage.class)
				.info(CLASS_NAME + "-" + "product name validation happen successfully");

		enterProductCodeIntoProductcodeTextField(productcode);

		clickProductCategoryDropdown();
		// selectCategoryDropdownoption(categoryoption);
		enterPriceCatalogntoSearchiconField(categoryoption);
		selectDropdownOption(categoryoption, BaseTest.platformType);

		clickAttributeSection(BaseTest.platformType);

		clickProductPricingSection(BaseTest.platformType);

		// enterProductPriceIntoProductPriceTextField(unitprice);

		clickPriceCatalogDropdown();
		// selectPriceCatalogDropdownoption(pricecatalog);
		enterPriceCatalogntoSearchiconField(Salespricecatalog);
		selectDropdownOption(Salespricecatalog, BaseTest.platformType);
		enterProductPriceIntoProductPriceTextField(unitprice);

		clickPriceCatalogDropdown();
		enterPriceCatalogntoSearchiconField(SpecialOfferPriceCatalog);
		selectDropdownOption(SpecialOfferPriceCatalog, BaseTest.platformType);
		enterProductPriceIntoProductPriceTextField(unitprice);

		clickPriceCatalogDropdown();
		enterPriceCatalogntoSearchiconField(purchasePriceCatalog);
		selectDropdownOption(purchasePriceCatalog, BaseTest.platformType);
		enterProductPriceIntoProductPriceTextField(unitprice);

		clickPriceCatalogDropdown();
		// selectPriceCatalogDropdownoption(pricecatalog);
		enterPriceCatalogntoSearchiconField(Salespricecatalog);
		selectDropdownOption(Salespricecatalog, BaseTest.platformType);
		// scrollToElementByText("Fixed Price", DriverManager.getMobileDriver());

		clickOnSaveIcon();
	}
    
	//Modified by Vivek on 29/12/25
	public void batchProductCreationWithMandatoryDataWithPurchasePrice(String productname, String productcode,
			String manageByOption, int unitprice, String pricecatalogName) {
		clickProductAddIcon();

		String productnameheadertext = getProductnameHeader(BaseTest.platformType);
		Assert.assertEquals(productnameheadertext, "Product Name");
		BaseTest.getLogger(ProductCreationPage.class)
				.info(CLASS_NAME + "-" + "product name validation happen successfully");

		enterProductNameIntoProductNameTextField(productname);

		String productcodeheadertext = getProductcodeHeader(BaseTest.platformType);
		Assert.assertEquals(productcodeheadertext, "Product Code");
		BaseTest.getLogger(ProductCreationPage.class)
				.info(CLASS_NAME + "-" + "product name validation happen successfully");

		enterProductCodeIntoProductcodeTextField(productcode);

		clickAttributeSection(BaseTest.platformType);
		scrollByText("Manage By", DriverManager.getMobileDriver(), BaseTest.platformType);

		String manageByheadertext = getmanageByHeader(BaseTest.platformType);

		Assert.assertEquals(manageByheadertext, "Manage By");
		BaseTest.getLogger(ProductCreationPage.class)
				.info(CLASS_NAME + "-" + "manage By header validation happen successfully");
		clickManageByDropdown();
		// clickPriceCatalogDropdown();
		enterPriceCatalogntoSearchiconField(manageByOption);
		selectDropdownOption(manageByOption, BaseTest.platformType);

		clickProductPricingSection(BaseTest.platformType);

		clickPriceCatalogDropdown();
		enterPriceCatalogntoSearchiconField(pricecatalogName);
		selectDropdownOption(pricecatalogName, BaseTest.platformType);
		enterProductPriceIntoProductPriceTextField(unitprice);
		clickOnSaveIcon();

	}

	public void batchProductCreationWithSalesPrice(String productname, String productCode, String categoryName,
			String manageByOption, int unitPrice) {
		clickProductAddIcon();

		// String productnameheadertext = getProductnameHeader(BaseTest.platform);
		// Assert.assertEquals(productnameheadertext, "Product Name");
		// BaseTest.getLogger(ProductcreationPage.class).info(className+"-"+"product
		// name validation happen successfully");

		enterProductNameIntoProductNameTextField(productname);

		String productcodeheadertext = getProductcodeHeader(BaseTest.platformType);
		Assert.assertEquals(productcodeheadertext, "Product Code");
		BaseTest.getLogger(ProductCreationPage.class)
				.info(CLASS_NAME + "-" + "product name validation happen successfully");
		enterProductCodeIntoProductcodeTextField(productCode);

		clickProductCategoryDropdown();
		// selectCategoryDropdownoption(categoryoption);
		enterPriceCatalogntoSearchiconField(categoryName);
		selectDropdownOption(categoryName, BaseTest.platformType);

		clickAttributeSection(BaseTest.platformType);
		scrollToElementByText("Manage By", DriverManager.getMobileDriver());
		String manageByheadertext = getmanageByHeader(BaseTest.platformType);
		Assert.assertEquals(manageByheadertext, "Manage By");
		BaseTest.getLogger(ProductCreationPage.class)
				.info(CLASS_NAME + "-" + "manage By header validation happen successfully");
		clickManageByDropdown();
		// clickPriceCatalogDropdown();
		enterPriceCatalogntoSearchiconField(manageByOption);
		selectDropdownOption(manageByOption, BaseTest.platformType);
		try {
			clickCustom(allowNegativeStockCheckBox, "allowNegativeStockCheckBox", TIMEOUT,
					DriverManager.getMobileDriver());
			BaseTest.getErrorLogger()
					.error(CLASS_NAME + "" + "allow negative stock radio button clicked successfully" + "Fail");
		} catch (Exception e) {
			BaseTest.getLogger(getClass())
					.info(CLASS_NAME + "-" + "allow negative stock radio button not clicked" + "pass");
		}

		clickProductPricingSection(BaseTest.platformType);

		enterProductPriceIntoProductPriceTextField(unitPrice);
		clickOnSaveIcon();

	}

	public void createModifierProduct(String productname, String productCode, String categoryName, int unitprice) {
		clickProductAddIcon();

		String productnameheadertext = getProductnameHeader(BaseTest.platformType);
		Assert.assertEquals(productnameheadertext, "Product Name");
		BaseTest.getLogger(ProductCreationPage.class)
				.info(CLASS_NAME + "-" + "product name validation happen successfully");

		enterProductNameIntoProductNameTextField(productname);

		String productcodeheadertext = getProductcodeHeader(BaseTest.platformType);
		Assert.assertEquals(productcodeheadertext, "Product Code");
		BaseTest.getLogger(ProductCreationPage.class)
				.info(CLASS_NAME + "-" + "product name validation happen successfully");
		enterProductCodeIntoProductcodeTextField(productCode);

		clickProductCategoryDropdown();
		enterPriceCatalogntoSearchiconField(categoryName);
		selectDropdownOption(categoryName, BaseTest.platformType);
		clickProductPricingSection(BaseTest.platformType);

		enterProductPriceIntoProductPriceTextField(unitprice);
		clickOnSaveIcon();
	}

	public void createProductByMappingModifierProduct(String productname, String productCode, String categoryName,
			String modifier, int unitprice) {
		clickProductAddIcon();

		String productnameheadertext = getProductnameHeader(BaseTest.platformType);
		Assert.assertEquals(productnameheadertext, "Product Name");
		BaseTest.getLogger(ProductCreationPage.class)
				.info(CLASS_NAME + "-" + "product name validation happen successfully");

		enterProductNameIntoProductNameTextField(productname);

		String productcodeheadertext = getProductcodeHeader(BaseTest.platformType);
		Assert.assertEquals(productcodeheadertext, "Product Code");
		BaseTest.getLogger(ProductCreationPage.class)
				.info(CLASS_NAME + "-" + "product name validation happen successfully");
		enterProductCodeIntoProductcodeTextField(productCode);

		clickProductCategoryDropdown();
		enterPriceCatalogntoSearchiconField(categoryName);
		selectDropdownOption(categoryName, BaseTest.platformType);

		clickAttributeSection(BaseTest.platformType);
		scrollByText("Manage By", DriverManager.getMobileDriver(), BaseTest.platformType);

		clickSelectModifierBtn();

		// scrollToElementByText(modifier, DriverManager.getMobileDriver());

		clickonModifierProductRadioBtn(productname, BaseTest.platformType);
		clickonModifierProductSaveBtn();
		clickProductPricingSection(BaseTest.platformType);

		enterProductPriceIntoProductPriceTextField(unitprice);
		clickOnSaveIcon();

	}

	public String createNonAllowRawMaterial(String productname, String productcode, int unitprice, String productType,
			String platform) throws Exception {
		if (platform.equalsIgnoreCase("android")) {
			clickProductAddIcon();
			String productnameheadertext = getProductnameHeader(BaseTest.platform);
			Assert.assertEquals(productnameheadertext, "Product Name");
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "product name validation happen successfully");
			enterProductNameIntoProductNameTextField(productname);
			String productcodeheadertext = getProductcodeHeader(BaseTest.platform);
			Assert.assertEquals(productcodeheadertext, "Product Code");
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "product name validation happen successfully");
			enterProductCodeIntoProductcodeTextField(productcode);
			String rawName = getAttributeValue(productNameTextField, DriverManager.getMobileDriver(), TIMEOUT, "text");
			try {
				scrollToElementByText("Parent Product", DriverManager.getMobileDriver());
				WebElement productTypeHeader = DriverManager.getMobileDriver()
						.findElement(By.xpath("//android.widget.TextView[@text='Product Type']"));
				String productTypeText = getAttributeValue(productTypeHeader, DriverManager.getMobileDriver(), TIMEOUT,
						"text");
				Assert.assertEquals(productTypeText, "Product Type");
				BaseTest.getLogger(ProductCreationPage.class)
						.info(CLASS_NAME + "-" + "Product Type header validation happen successfully");
				waitForElementVisibility(productTypeDropDown, TIMEOUT, DriverManager.getMobileDriver());
				clickCustom(productTypeDropDown, "Product Type Drop Down", TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(ProductCreationPage.class)
						.info(CLASS_NAME + "-" + "Product Type Drop Down clicked successfully");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Product Type Drop Down not clicked", e.getMessage());
				throw e;
			}
			try {
				waitForElementVisibility(rawMaterialOption, TIMEOUT, DriverManager.getMobileDriver());
				clickCustom(rawMaterialOption, "Raw Material Option", TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(ProductCreationPage.class)
						.info(CLASS_NAME + "-" + "Raw Material Option clicked successfully");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Raw Material not clicked", e.getMessage());
				throw e;
			}
			clickAttributeSection(BaseTest.platform);
			verifyAndClickAllowNegativeStockCheckBox(BaseTest.platform);
			clickProductPricingSection(BaseTest.platform);
			enterProductPriceIntoProductPriceTextField(unitprice);
			clickOnSaveIcon();
			return rawName;
		}

		else {
			clickProductAddIcon();
			String productnameheadertext = getProductnameHeader(BaseTest.platform);
			Assert.assertEquals(productnameheadertext, "Product Name");
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "product name validation happen successfully");
			enterProductNameIntoProductNameTextField(productname);
			String productcodeheadertext = getProductcodeHeader(BaseTest.platform);
			Assert.assertEquals(productcodeheadertext, "Product Code");

			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "product name validation happen successfully");
			enterProductCodeIntoProductcodeTextField(productcode);
			// Return.click();
			String rawName = getAttributeValue(productNameTextField, DriverManager.getMobileDriver(), TIMEOUT, "text");
			try {

				clickCustom(productTypeDropDown, "Product Type Drop Down", TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(ProductCreationPage.class)
						.info(CLASS_NAME + "-" + "Product Type Drop Down clicked successfully");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Product Type Drop Down not clicked", e.getMessage());
				throw e;
			}
			try {
				enterDataIntoProducttypeSearchBar(productType);
				selectProdutType(productType);

				BaseTest.getLogger(ProductCreationPage.class)
						.info(CLASS_NAME + "-" + "Raw Material Option clicked successfully");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Raw Material not clicked", e.getMessage());
				throw e;
			}
			clickAttributeSection(BaseTest.platform);
			verifyAndClickAllowNegativeStockCheckBox(BaseTest.platform);
			clickProductPricingSection(BaseTest.platform);
			enterProductPriceIntoProductPriceTextField(unitprice);
			clickOnSaveIcon();
			return rawName;

		}
	}

	public String getAllowNegativeStockHeader() {
		String allowNegativeStockHeaderText = getAttributeValue(allowNegativeStockTxt, DriverManager.getMobileDriver(),
				TIMEOUT, "text");
		return allowNegativeStockHeaderText;
	}

	public void verifyAndClickAllowNegativeStockCheckBox(String platform) throws Exception {
		if (platform.equalsIgnoreCase("android")) {
			try {
				scrollToElementByText("Allow Negative Stock", DriverManager.getMobileDriver());
				String allowNegativeStockText = getAllowNegativeStockHeader();
				if (!allowNegativeStockText.equals("Allow Negative Stock")) {
//					throw new AssertionError(
//							"Expected header text 'Allow Negative Stock', but found: " + allowNegativeStockText);
				}
				clickCustom(allowNegativeStockCheckBox, "allowNegativeStockCheckBox", TIMEOUT,
						DriverManager.getMobileDriver());
				BaseTest.getLogger(ProductCreationPage.class)
						.info(CLASS_NAME + "-" + "Allow Negative Stock Checkbox unchecked successfully");
			} catch (Exception e) {
				BaseTest.getErrorLogger()
						.error(CLASS_NAME + "-" + "Failed to click Allow Negative Stock Checkbox: " + e.getMessage(), e);
				throw e;
			}
		}

		else {
			clickCustom(allowNegativeStockCheckBox, "allowNegativeStockCheckBox", TIMEOUT,
					DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "Allow Negative Stock Checkbox unchecked successfully");

		}
	}

	public String createMakeProduct(String productname, String productcode, int unitprice, String procurementMethod,
			String platfrom) throws Exception {

		if (platfrom.equalsIgnoreCase("android")) {
			clickProductAddIcon();
			String productnameheadertext = getProductnameHeader(BaseTest.platform);
			Assert.assertEquals(productnameheadertext, "Product Name");
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "product name validation happen successfully");
			enterProductNameIntoProductNameTextField(productname);
			String productcodeheadertext = getProductcodeHeader(BaseTest.platform);
			Assert.assertEquals(productcodeheadertext, "Product Code");
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "product name validation happen successfully");
			enterProductCodeIntoProductcodeTextField(productcode);
			clickAttributeSection(BaseTest.platform);
			String makeName = getAttributeValue(productNameTextField, DriverManager.getMobileDriver(), TIMEOUT, "text");
			try {
				scrollToElementByText("Manage By", DriverManager.getMobileDriver());
				String procurementMethodText = getProcurementmethodHeader(BaseTest.platform);
				Assert.assertEquals(procurementMethodText, "Procurement Method");
				BaseTest.getLogger(ProductCreationPage.class)
						.info(CLASS_NAME + "-" + "Procurement Method header validation happen successfully");
				waitForElementVisibility(procurementMethodDropDown, TIMEOUT, DriverManager.getMobileDriver());
				clickCustom(procurementMethodDropDown, "Procurement Method Drop Down", TIMEOUT,
						DriverManager.getMobileDriver());
				BaseTest.getLogger(ProductCreationPage.class)
						.info(CLASS_NAME + "-" + "Procurement Method Drop Down clicked successfully");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Procurement Method Drop Down not clicked",
						e.getMessage());
				throw e;
			}
			try {
				clickCustom(makeOption, "Make Option", TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(ProductCreationPage.class)
						.info(CLASS_NAME + "-" + "Make Option clicked successfully");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Make Option not clicked", e.getMessage());
				throw e;
			}
			clickProductPricingSection1(BaseTest.platform);
			enterProductPriceIntoProductPriceTextField(unitprice);
			clickOnSaveIcon();
			return makeName;
		}

		else {

			clickProductAddIcon();
			String productnameheadertext = getProductnameHeader(BaseTest.platform);
			Assert.assertEquals(productnameheadertext, "Product Name");
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "product name validation happen successfully");
			enterProductNameIntoProductNameTextField(productname);
			String productcodeheadertext = getProductcodeHeader(BaseTest.platform);
			Assert.assertEquals(productcodeheadertext, "Product Code");
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "product name validation happen successfully");
			enterProductCodeIntoProductcodeTextField(productcode);
			clickAttributeSection(BaseTest.platform);
			String makeName = getAttributeValue(productNameTextField, DriverManager.getMobileDriver(), TIMEOUT, "text");
			try {
				scrollToElementByText("Manage By", DriverManager.getMobileDriver());
				String procurementMethodText = getProcurementmethodHeader(BaseTest.platform);
				Assert.assertEquals(procurementMethodText, "Procurement Method");
				BaseTest.getLogger(ProductCreationPage.class)
						.info(CLASS_NAME + "-" + "Procurement Method header validation happen successfully");
				waitForElementVisibility(procurementMethodDropDown, TIMEOUT, DriverManager.getMobileDriver());
				clickCustom(procurementMethodDropDown, "Procurement Method Drop Down", TIMEOUT,
						DriverManager.getMobileDriver());
				BaseTest.getLogger(ProductCreationPage.class)
						.info(CLASS_NAME + "-" + "Procurement Method Drop Down clicked successfully");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Procurement Method Drop Down not clicked",
						e.getMessage());
				throw e;
			}
			try {
				enterdataintoprocurementMethodDropDownSearchBar(procurementMethod);
				selectProcurementMethodDropdownoption(procurementMethod, BaseTest.platform);

			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Make Option not clicked", e.getMessage());
				throw e;
			}
			clickProductPricingSection(BaseTest.platform);
			enterProductPriceIntoProductPriceTextField(unitprice);
			clickOnSaveIcon();
			return makeName;
		}

	}

	public void clickOnBackIconInProductPreview() {
		try {
			clickCustom(backIcon, "back icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCreationPage.class).info(CLASS_NAME + "-" + "back icon clicked successfully");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "back icon nott clicked", e);
			throw e;
		}
	}

	public String rawMaterial(String productname, String productcode, int unitprice, String productype, String platform)
			throws Exception {
		if (platform.equalsIgnoreCase("android")) {

			clickProductAddIcon();
			String productnameheadertext = getProductnameHeader(BaseTest.platformType);
			Assert.assertEquals(productnameheadertext, "Product Name");
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "product name validation happen successfully");
			enterProductNameIntoProductNameTextField(productname);
			String productcodeheadertext = getProductcodeHeader(BaseTest.platformType);
			Assert.assertEquals(productcodeheadertext, "Product Code");
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "product name validation happen successfully");
			enterProductCodeIntoProductcodeTextField(productcode);
			String rawName = getAttributeValue(productNameTextField, DriverManager.getMobileDriver(), TIMEOUT, "text");
			try {
				scrollToElementByText("Parent Product", DriverManager.getMobileDriver());
				WebElement productTypeHeader = DriverManager.getMobileDriver()
						.findElement(By.xpath("//android.widget.TextView[@text='Product Type']"));
				String productTypeText = getAttributeValue(productTypeHeader, DriverManager.getMobileDriver(), TIMEOUT,
						"text");
				Assert.assertEquals(productTypeText, "Product Type");
				BaseTest.getLogger(ProductCreationPage.class)
						.info(CLASS_NAME + "-" + "Product Type header validation happen successfully");
				waitForElementVisibility(productTypeDropDown, TIMEOUT, DriverManager.getMobileDriver());
				clickCustom(productTypeDropDown, "Product Type Drop Down", TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(ProductCreationPage.class)
						.info(CLASS_NAME + "-" + "Product Type Drop Down clicked successfully");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Product Type Drop Down not clicked", e.getMessage());
				throw e;
			}
			try {
				waitForElementVisibility(rawMaterialOption, TIMEOUT, DriverManager.getMobileDriver());
				clickCustom(rawMaterialOption, "Raw Material Option", TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(ProductCreationPage.class)
						.info(CLASS_NAME + "-" + "Raw Material Option clicked successfully");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Raw Material not clicked", e.getMessage());
				throw e;
			}

			clickProductPricingSection(BaseTest.platformType);
			enterProductPriceIntoProductPriceTextField(unitprice);
			clickOnSaveIcon();
			return rawName;
		}

		else

		{
			clickProductAddIcon();
			String productnameheadertext = getProductnameHeader(BaseTest.platformType);
			Assert.assertEquals(productnameheadertext, "Product Name");
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "product name validation happen successfully");
			enterProductNameIntoProductNameTextField(productname);
			String productcodeheadertext = getProductcodeHeader(BaseTest.platformType);
			Assert.assertEquals(productcodeheadertext, "Product Code");

			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "product name validation happen successfully");
			enterProductCodeIntoProductcodeTextField(productcode);
			String rawName = getAttributeValue(productNameTextField, DriverManager.getMobileDriver(), TIMEOUT, "text");
			try {
				returnEle.click();
				clickCustom(productTypeDropDown, "Product Type Drop Down", TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(ProductCreationPage.class)
						.info(CLASS_NAME + "-" + "Product Type Drop Down clicked successfully");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Product Type Drop Down not clicked", e.getMessage());
				throw e;
			}
			try {
				enterDataIntoProducttypeSearchBar(productype);
				selectProdutType(productype);

				BaseTest.getLogger(ProductCreationPage.class)
						.info(CLASS_NAME + "-" + "Raw Material Option clicked successfully");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Raw Material not clicked", e.getMessage());
				throw e;
			}
			clickProductPricingSection(BaseTest.platformType);
			enterProductPriceIntoProductPriceTextField(unitprice);
			clickOnSaveIcon();
			return rawName;

		}
	}

	public void createNonNegativeStockProductWithMandatoryDetails(String productname, String productcode, int unitprice)
			throws Exception {
		try {
			clickProductAddIcon();
			String productnameheadertext = getProductnameHeader(BaseTest.platformType);
			Assert.assertEquals(productnameheadertext, "Product Name");
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "product name validation happen successfully");
			enterProductNameIntoProductNameTextField(productname);
			String productcodeheadertext = getProductcodeHeader(BaseTest.platformType);
			Assert.assertEquals(productcodeheadertext, "Product Code");
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "product name validation happen successfully");
			enterProductCodeIntoProductcodeTextField(productcode);
			clickAttributeSection(BaseTest.platformType);
			verifyAndClickAllowNegativeStockCheckBox(BaseTest.platformType);
			clickProductPricingSection(BaseTest.platformType);
			enterProductPriceIntoProductPriceTextField(unitprice);
			clickOnSaveIcon();
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product not created", e);
			throw e;
		}
	}

	public void newproductCreationAtInvoice(String productname, String productcode, int unitprice) throws Exception {
		try {

			String productnameheadertext = getProductnameHeader(BaseTest.platform);
			Assert.assertEquals(productnameheadertext, "Product Name");
			BaseTest.getLogger(ProductCreationPage.class).info("product name validation happen successfully");
			enterProductNameIntoProductNameTextField(productname);
			String productcodeheadertext = getProductcodeHeader(BaseTest.platform);
			Assert.assertEquals(productcodeheadertext, "Product Code");
			BaseTest.getLogger(ProductCreationPage.class).info("product name validation happen successfully");
			enterProductCodeIntoProductcodeTextField(productcode);
			clickProductPricingSection(BaseTest.platform);
			enterProductPriceIntoProductPriceTextField(unitprice);
			clickOnSaveIcon();
		} catch (Exception e) {
			BaseTest.getErrorLogger().error("product not created", e);
			throw e;
		}
	}

	public void newChildPproductCreationWithMandatoryDetails(String productname, String productcode,
			String parentProductName, int unitprice, String platform) throws Exception {
		if (platform.equalsIgnoreCase("android")) {
			try {
				clickProductAddIcon();
				String productnameheadertext = getProductnameHeader(BaseTest.platformType);
				Assert.assertEquals(productnameheadertext, "Product Name");
				BaseTest.getLogger(ProductCreationPage.class)
						.info(CLASS_NAME + "-" + "product name validation happen successfully");
				enterProductNameIntoProductNameTextField(productname);
				String productcodeheadertext = getProductcodeHeader(BaseTest.platformType);
				Assert.assertEquals(productcodeheadertext, "Product Code");
				BaseTest.getLogger(ProductCreationPage.class)
						.info(CLASS_NAME + "-" + "product name validation happen successfully");
				enterProductCodeIntoProductcodeTextField(productcode);
				scrollToElementByResourceId("Parent Product", DriverManager.getMobileDriver());
				BaseTest.getLogger(ProductCreationPage.class)
						.info(CLASS_NAME + "-" + "Scrolled to parent product field");
				clickCustom(parentProductDropdown, "Parent Product Dropdown", TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(ProductCreationPage.class)
						.info(CLASS_NAME + "-" + "Parent Product Dropdown clicked successfully");
				sendKeys(searchBox, "search box", parentProductName, TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(ProductCreationPage.class)
						.info(CLASS_NAME + "-" + "Parent product entered into search box");
				clickCustom(firstParentProductOption, "First Parent Product Option", TIMEOUT,
						DriverManager.getMobileDriver());
				BaseTest.getLogger(ProductCreationPage.class)
						.info(CLASS_NAME + "-" + "First Parent Product Option selected successfully");
				clickProductPricingSection(BaseTest.platformType);
				enterProductPriceIntoProductPriceTextField(unitprice);
				clickOnSaveIcon();
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product not created", e);
				throw e;
			}
		} else {
			try {

				clickProductAddIcon();
				String productnameheadertext = getProductnameHeader(BaseTest.platformType);
				Assert.assertEquals(productnameheadertext, "Product Name");
				BaseTest.getLogger(ProductCreationPage.class)
						.info(CLASS_NAME + "-" + "product name validation happen successfully");
				enterProductNameIntoProductNameTextField(productname);
				String productcodeheadertext = getProductcodeHeader(BaseTest.platformType);
				Assert.assertEquals(productcodeheadertext, "Product Code");
				BaseTest.getLogger(ProductCreationPage.class)
						.info(CLASS_NAME + "-" + "product name validation happen successfully");
				enterProductCodeIntoProductcodeTextField(productcode);
				returnEle.click();
				scrollByText("Parent Product", DriverManager.getMobileDriver(), BaseTest.platformType);
				BaseTest.getLogger(ProductCreationPage.class)
						.info(CLASS_NAME + "-" + "Scrolled to parent product field");

				clickCustom(parentProductDropdown, "Parent Product Dropdown", TIMEOUT, DriverManager.getMobileDriver());

				BaseTest.getLogger(ProductCreationPage.class)
						.info(CLASS_NAME + "-" + "Parent Product Dropdown clicked successfully");
				sendKeys(searchBox, "search box", parentProductName, TIMEOUT, DriverManager.getMobileDriver());

				By productLocator = By.xpath("//XCUIElementTypeStaticText[@name='" + parentProductName + "']");
				WebElement ele = DriverManager.getMobileDriver().findElement(productLocator);
				BaseTest.getLogger(ProductCreationPage.class)
						.info(CLASS_NAME + "-" + "Parent product entered into search box");
				clickCustom(ele, "First Parent Product Option", TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(ProductCreationPage.class)
						.info(CLASS_NAME + "-" + "First Parent Product Option selected successfully");
				clickProductPricingSection(BaseTest.platformType);
				enterProductPriceIntoProductPriceTextField(unitprice);
				clickOnSaveIcon();
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product not created", e);
				throw e;
			}

		}
	}

	public void createMultipleProducts(int num) throws Exception {
		try {
			Faker faker = new Faker();
			for (int i = 0; i < num; i++) {
				int unitprice = random();
				String randomCharacter = randomString(3);
				String productcode = unitprice + "_" + i + randomCharacter;
				String productname = faker.commerce().productName();
				newproductCreationWithMandatoryDetails(productname, productcode, "Default", unitprice);
				Map<String, String> productDetails = new HashMap<>();
				productDetails.put("productCode", productcode);
				productDetails.put("productName", productname);
				productDetailsList.add(productDetails);
				clickOnBackIconInProductPreview();
			}
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to create multiple products", e);
			throw e;
		}
	}

	public Map<String, String> getProductDetails(int index) {
		if (index >= 0 && index < productDetailsList.size()) {
			return productDetailsList.get(index);
		}
		return null;
	}

	public void tapPricing() {
		IOSDriver driver = (IOSDriver) DriverManager.getMobileDriver();
		new TouchAction<>(driver).tap(PointOption.point(327, 466)).perform();
	}

	public void productCreationForBrand(String productname, String productcode, int unitprice, String categoryoption,
			String brandoption) {
		clickProductAddIcon();

		String productnameheadertext = getProductnameHeader(BaseTest.platformType);
		Assert.assertEquals(productnameheadertext, "Product Name");
		BaseTest.getLogger(ProductCreationPage.class)
				.info(CLASS_NAME + "-" + "product name validation happen successfully");

		enterProductNameIntoProductNameTextField(productname);

		String productcodeheadertext = getProductcodeHeader(BaseTest.platformType);
		Assert.assertEquals(productcodeheadertext, "Product Code");
		BaseTest.getLogger(ProductCreationPage.class)
				.info(CLASS_NAME + "-" + "product name validation happen successfully");

		enterProductCodeIntoProductcodeTextField(productcode);

		clickProductCategoryDropdown();
		// selectCategoryDropdownoption(categoryoption);
		enterPriceCatalogntoSearchiconField(categoryoption);
		selectDropdownOption(categoryoption, BaseTest.platformType);
		scrollToElementByAccessibilityId("Product Description", DriverManager.getMobileDriver());

		
		clickProductBrandDropdown();
		// selectBrandDropdownoption(brandoption);
		enterPriceCatalogntoSearchiconField(brandoption);
		selectDropdownOption(brandoption, BaseTest.platformType);

	}

	public void validationInProductPreview(String productcode, String categoryname, int unitprice, int MRP, int MSP,
			String specialpricecatalog, String purchasepricecatalog) {
		// product code validation in preview
		String productcodeInPreview = getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		scrollToElementByText("Minimum Selling Price", DriverManager.getMobileDriver());
		String productMSPPriceInPreview = fetchproductMSPPriceInPreview();
		String Minimumprice = String.valueOf(MSP);
		Assert.assertEquals(productMSPPriceInPreview, Minimumprice);

		String productMRPPriceInPreview = fetchproductMRPPriceInPreview();
		String Maximumprice = String.valueOf(MRP);
		Assert.assertEquals(productMRPPriceInPreview, Maximumprice);

		clickPricecatalogFieldInPreview();

		enterPriceCatalogntoSearchiconField(specialpricecatalog);
		selectDropdownOption(specialpricecatalog, BaseTest.platformType);

		// product price validation in preview

		String productPriceInPreview1 = fetchproductPriceInPreviewforOtherCatalog();
		String UP1 = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview1, UP1);

		// scrollToElementByText("Maximum Selling Price",
		// DriverManager.getMobileDriver());
		String productMSPPriceInPreview2 = fetchproductMSPPriceInPreview();
		String Minimumprice1 = String.valueOf(MSP);
		Assert.assertEquals(productMSPPriceInPreview2, Minimumprice1);

		String productMRPPriceInPreview1 = fetchproductMRPPriceInPreview();
		String Maximumprice1 = String.valueOf(MRP);
		Assert.assertEquals(productMRPPriceInPreview1, Maximumprice1);

		clickPricecatalogFieldInPreview();
		enterPriceCatalogntoSearchiconField(purchasepricecatalog);
		selectDropdownOption(purchasepricecatalog, BaseTest.platformType);

		// product price validation in preview

		String productPriceInPreview2 = fetchproductPriceInPreview();
		String UP2 = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview2, UP2);

	}

	public void productEditFunctionality(String productname) {

		try {

			clearCustom(productNameTextField, "productname", TIMEOUT, DriverManager.getMobileDriver());
			enterProductNameIntoProductNameTextField(productname);

			try {
				productCodeTextField.click();
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product code field clickable" + "Fail");

			} catch (Exception e) {
				BaseTest.getLogger(getClass()).info(CLASS_NAME + "-" + "Product code field is not clickable" + "pass");
			}

			scrollToElementByText("Product Type", DriverManager.getMobileDriver());

			try {
				productTypeDropDown.click();
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product type dropdown clickable" + "Fail");
			} catch (Exception e) {
				BaseTest.getLogger(getClass()).info(CLASS_NAME + "-" + "Product type dropdown not clickable" + "pass");
			}

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product not created", e);
			throw e;
		}

	}

	public void createFixedPriceProduct(String productname, String productcode, String categoryoption, int unitprice) {
		clickProductAddIcon();
		String productnameheadertext = getProductnameHeader(BaseTest.platformType);
		Assert.assertEquals(productnameheadertext, "Product Name");
		BaseTest.getLogger(ProductCreationPage.class)
				.info(CLASS_NAME + "-" + "product name validation happen successfully");

		enterProductNameIntoProductNameTextField(productname);

		String productcodeheadertext = getProductcodeHeader(BaseTest.platformType);
		Assert.assertEquals(productcodeheadertext, "Product Code");
		BaseTest.getLogger(ProductCreationPage.class)
				.info(CLASS_NAME + "-" + "product name validation happen successfully");

		enterProductCodeIntoProductcodeTextField(productcode);

		clickProductCategoryDropdown();
		// selectCategoryDropdownoption(categoryoption);
		enterPriceCatalogntoSearchiconField(categoryoption);
		selectDropdownOption(categoryoption, BaseTest.platformType);

		clickProductPricingSection(BaseTest.platformType);

		enterProductPriceIntoProductPriceTextField(unitprice);

		scrollToElementByAccessibilityId("Fixed Price", DriverManager.getMobileDriver());

		clickFixedPriceCheckBox();
		clickOnSaveIcon();
	}

	public void verifyErrorPopupOnDuplicateProductCode(String productname, String productcode) {
		clickProductAddIcon();

		String productnameheadertext = getProductnameHeader(BaseTest.platformType);
		Assert.assertEquals(productnameheadertext, "Product Name");
		BaseTest.getLogger(ProductCreationPage.class)
				.info(CLASS_NAME + "-" + "product name validation happen successfully");

		enterProductNameIntoProductNameTextField(productname);

		String productcodeheadertext = getProductcodeHeader(BaseTest.platformType);
		Assert.assertEquals(productcodeheadertext, "Product Code");
		BaseTest.getLogger(ProductCreationPage.class)
				.info(CLASS_NAME + "-" + "product name validation happen successfully");

		enterProductCodeIntoProductcodeTextField(productcode);
		clickOnSaveIcon();

		String errorMsg = getDuplicateProductCodeErrorMsg();
		Assert.assertEquals(errorMsg, "Product code already exists");

	}

	public void UnitPriceAndMRPValidations_AgainstMSP(String productname, String productcode) {
		clickProductAddIcon();

		String productnameheadertext = getProductnameHeader(BaseTest.platformType);
		Assert.assertEquals(productnameheadertext, "Product Name");
		BaseTest.getLogger(ProductCreationPage.class)
				.info(CLASS_NAME + "-" + "product name validation happen successfully");

		enterProductNameIntoProductNameTextField(productname);

		String productcodeheadertext = getProductcodeHeader(BaseTest.platformType);
		Assert.assertEquals(productcodeheadertext, "Product Code");
		BaseTest.getLogger(ProductCreationPage.class)
				.info(CLASS_NAME + "-" + "product name validation happen successfully");

		enterProductCodeIntoProductcodeTextField(productcode);

		clickProductPricingSection(BaseTest.platformType);

	}

	public void unitPriceMorethanMrp(int unitPrice, int MRP) {
		// Enter unit price
		enterProductPriceIntoProductPriceTextField(unitPrice);

		// Enter MRP lessthan unit price
		enterProductMRPPriceIntoProductPriceTextField(MRP);

		// click on save icon
		clickOnSaveIcon();

		String unitPriceAndMRPValidation = getUnitPriceAndMRPValidationErrorMsg();
		Assert.assertEquals(unitPriceAndMRPValidation,
				"Unit price should be less than or equals to max retail price in Standard Sales Price");
		BaseTest.getLogger(ProductCreationPage.class)
				.info(CLASS_NAME + "-" + "product unit price and MRP validation happen successfully");
		clickonModifierProductSaveBtn();

	}

	public void plunitPriceMorethanMrp(int unitPrice, int MRP) {
		// Enter unit price
		enterProductPriceIntoProductPriceTextField(unitPrice);

		// Enter MRP lessthan unit price
		enterProductMRPPriceIntoProductPriceTextField(MRP);

		// click on save icon
		clickOnPricecatalogSaveIcon();

		String unitPriceAndMRPValidation = getUnitPriceAndMRPValidationErrorMsg();
		Assert.assertEquals(unitPriceAndMRPValidation, "MRP cannot be less than Unit price in Standard Sales Price");
		BaseTest.getLogger(ProductCreationPage.class)
				.info(CLASS_NAME + "-" + "product unit price and MRP validation happen successfully");
		clickonpopupOkBtn();

	}

	public void unitPriceLesshanMSP(int unitPrice, int MSP) {

		// clearCustom(unitpricetextfield, "unit price", timeout,
		// DriverManager.getMobileDriver());
		clearCustom(maximumRetailPrice, "unit price", TIMEOUT, DriverManager.getMobileDriver());
		// Enter unit price
		enterProductPriceIntoProductPriceTextField(unitPrice);

		// Enter MSP morethan unit price
		enterProductMSPPriceIntoProductPriceTextField(MSP);

		// click on save icon
		clickOnSaveIcon();

		String unitPriceAndMRPValidation = getUnitPriceAndMRPValidationErrorMsg();
		Assert.assertEquals(unitPriceAndMRPValidation,
				"Minimum Selling Price should be less than or equal to Unit Price");
		BaseTest.getLogger(ProductCreationPage.class)
				.info(CLASS_NAME + "-" + "product unit price and MRP validation happen successfully");
		clickonpopupOkBtn();

	}

	public void plunitPriceLesshanMSP(int unitPrice, int MSP) {

		// clearCustom(unitpricetextfield, "unit price", timeout,
		// DriverManager.getMobileDriver());
		clearCustom(maximumRetailPrice, "unit price", TIMEOUT, DriverManager.getMobileDriver());
		// Enter unit price
		enterProductPriceIntoProductPriceTextField(unitPrice);

		// Enter MSP morethan unit price
		enterProductMSPPriceIntoProductPriceTextField(MSP);

		// click on save icon
		clickOnPricecatalogSaveIcon();

		String unitPriceAndMRPValidation = getUnitPriceAndMRPValidationErrorMsg();
		Assert.assertEquals(unitPriceAndMRPValidation,
				"Minimum Selling Price should be less than or equal to Unit Price");
		BaseTest.getLogger(ProductCreationPage.class)
				.info(CLASS_NAME + "-" + "product unit price and MRP validation happen successfully");
		clickonpopupOkBtn();

	}

	public void mrpLessthanMSP(int MSP, int MRP) {
		clearCustom(unitPriceTextField, "unit price", TIMEOUT, DriverManager.getMobileDriver());
		// Enter MRP lessthan MSP
		enterProductMRPPriceIntoProductPriceTextField(MRP);

		// Enter MSP morethan MRP
		enterProductMSPPriceIntoProductPriceTextField(MSP);
		// click on save icon
		clickOnSaveIcon();

		String unitPriceAndMRPValidation = getUnitPriceAndMRPValidationErrorMsg();
		Assert.assertEquals(unitPriceAndMRPValidation,
				"Minimum Selling Price should be less than Maximum Retail Price");
		BaseTest.getLogger(ProductCreationPage.class)
				.info(CLASS_NAME + "-" + "product unit price and MRP validation happen successfully");
		clickonpopupOkBtn();

	}

	public void plmrpLessthanMSP(int MSP, int MRP) {
		clearCustom(unitPriceTextField, "unit price", TIMEOUT, DriverManager.getMobileDriver());
		// Enter MRP lessthan MSP
		enterProductMRPPriceIntoProductPriceTextField(MRP);

		// Enter MSP morethan MRP
		enterProductMSPPriceIntoProductPriceTextField(MSP);
		// click on save icon
		clickOnPricecatalogSaveIcon();

		String unitPriceAndMRPValidation = getUnitPriceAndMRPValidationErrorMsg();
		Assert.assertEquals(unitPriceAndMRPValidation,
				"Minimum Selling Price should be less than Maximum Retail Price");
		BaseTest.getLogger(ProductCreationPage.class)
				.info(CLASS_NAME + "-" + "product unit price and MRP validation happen successfully");
		clickonpopupOkBtn();

	}

//	public boolean isOptionPresentInDropdown(String optionName) {
//		List<WebElement> list = DriverManager.getMobileDriver().findElements(By.xpath("//android.widget.TextView"));
//
//		return list.stream().anyMatch(ele -> ele.getText().trim().equalsIgnoreCase(optionName));
//	}
	
	
	
	public boolean isOptionPresentInDropdown(String optionName) {
	    for (int attempt = 1; attempt <= 3; attempt++) {
	        try {
	            List<WebElement> list = DriverManager.getMobileDriver()
	                    .findElements(By.xpath("//android.widget.TextView"));

	            for (WebElement ele : list) {
	                if (ele.getText().trim().equalsIgnoreCase(optionName)) {
	                    return true;
	                }
	            }
	            return false;

	        } catch (StaleElementReferenceException e) {
	            BaseTest.getLogger(ProductCreationPage.class)
	                    .error("Stale element encountered while checking dropdown option '"
	                            + optionName + "'. Retrying attempt " + attempt);
	        }
	    }
	    return false;
	}


	public void createPurchasePriceProductByDeselectingSalesRadioButton(String productname, String productcode,
			int unitprice, String pricecatalogName) {
		try {
			clickProductAddIcon();

			String productnameheadertext = getProductnameHeader(BaseTest.platformType);
			Assert.assertEquals(productnameheadertext, "Product Name");
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "product name validation happen successfully");

			enterProductNameIntoProductNameTextField(productname);

			String productcodeheadertext = getProductcodeHeader(BaseTest.platformType);
			Assert.assertEquals(productcodeheadertext, "Product Code");
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "product name validation happen successfully");

			enterProductCodeIntoProductcodeTextField(productcode);

			clickAttributeSection(BaseTest.platformType);
			clickSalesPriceItemRadioBtn();

			clickProductPricingSection(BaseTest.platformType);

			clickPriceCatalogDropdown();
			Assert.assertFalse(isOptionPresentInDropdown("Standard Sales Price"));
			Assert.assertFalse(isOptionPresentInDropdown("Special Offers"));
			Assert.assertTrue(isOptionPresentInDropdown("Standard Purchase Price"));
			clickOnPriceCatelogSearchbar();
			enterPriceCatalogntoSearchiconField(pricecatalogName);
			clickOnSearchedPriceCatelog(pricecatalogName, BaseTest.platformType);

			enterProductPriceIntoProductPriceTextField(unitprice);

			clickOnSaveIcon();

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product not created", e);
			throw e;
		}
	}

	public void createSalesPriceProductByDeselectingPurchaseRadioButton(String productname, String productcode,
			int unitprice, String pricecatalogName) {
		try {
			clickProductAddIcon();

			String productnameheadertext = getProductnameHeader(BaseTest.platformType);
			Assert.assertEquals(productnameheadertext, "Product Name");
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "product name validation happen successfully");

			enterProductNameIntoProductNameTextField(productname);

			String productcodeheadertext = getProductcodeHeader(BaseTest.platformType);
			Assert.assertEquals(productcodeheadertext, "Product Code");
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "product name validation happen successfully");

			enterProductCodeIntoProductcodeTextField(productcode);

			clickAttributeSection(BaseTest.platformType);
			// clickPurchasePriceItemRadioBtn();
			// String makeName = getAttributeValue(productnametextfield,
			// DriverManager.getMobileDriver(), timeout, "text");
			try {
				scrollToElementByText("Manage By", DriverManager.getMobileDriver());
				String procurementMethodText = getProcurementmethodHeader(BaseTest.platform);
				Assert.assertEquals(procurementMethodText, "Procurement Method");
				BaseTest.getLogger(ProductCreationPage.class)
						.info(CLASS_NAME + "-" + "Procurement Method header validation happen successfully");
				waitForElementVisibility(procurementMethodDropDown, TIMEOUT, DriverManager.getMobileDriver());
				clickCustom(procurementMethodDropDown, "Procurement Method Drop Down", TIMEOUT,
						DriverManager.getMobileDriver());
				BaseTest.getLogger(ProductCreationPage.class)
						.info(CLASS_NAME + "-" + "Procurement Method Drop Down clicked successfully");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Procurement Method Drop Down not clicked",
						e.getMessage());
				throw e;
			}
			try {
				clickCustom(makeOption, "Make Option", TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(ProductCreationPage.class)
						.info(CLASS_NAME + "-" + "Make Option clicked successfully");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Make Option not clicked", e.getMessage());
				throw e;
			}

//			try {
//			    // Try clicking Purchase Item radio button
//			    clickPurchasePriceItemRadioBtn();
//
//			    // If click succeeded ⇒ this is a FAILURE scenario
//			    BaseTest.getLogger(ProductcreationPage.class)
//			            .info(className + " - Purchase Item radio button clicked — Script FAIL");
//
//			    Assert.fail("Purchase Item radio button should NOT be enabled/clickable, but it clicked!");
//			    
//			} catch (Exception e) {
//
//			    // Exception means it was NOT clickable ⇒ this is PASS scenario
//			    BaseTest.getLogger(ProductcreationPage.class)
//			            .info(className + " - Purchase Item radio button is disabled — Script PASS");
//			}

			clickProductPricingSection(BaseTest.platformType);

			clickPriceCatalogDropdown();
			threadSleep(new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
			Assert.assertTrue(isOptionPresentInDropdown("Standard Sales Price"));
			Assert.assertTrue(isOptionPresentInDropdown("Special Offers"));
			Assert.assertFalse(isOptionPresentInDropdown("Standard Purchase Price"));
			clickOnPriceCatelogSearchbar();
			enterPriceCatalogntoSearchiconField(pricecatalogName);
			clickOnSearchedPriceCatelog(pricecatalogName, BaseTest.platformType);

			enterProductPriceIntoProductPriceTextField(unitprice);

			clickOnSaveIcon();

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product not created", e);
			throw e;
		}
	}

	public void editProductWithMandatoryDetails(String productname, String categoryName, int unitprice) {

		try {

			String productnameheadertext = getProductnameHeader(BaseTest.platformType);
			Assert.assertEquals(productnameheadertext, "Product Name");
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "product name validation happen successfully");
			clearCustom(productNameTextField, "productname", TIMEOUT, DriverManager.getMobileDriver());
			enterProductNameIntoProductNameTextField(productname);

			String productcodeheadertext = getProductcodeHeader(BaseTest.platformType);
			Assert.assertEquals(productcodeheadertext, "Product Code");
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "product name validation happen successfully");
			clearCustom(productCodeTextField, "productname", TIMEOUT, DriverManager.getMobileDriver());

			clickProductCategoryDropdown();
			// selectCategoryDropdownoption(categoryoption);
			enterPriceCatalogntoSearchiconField(categoryName);
			selectDropdownOption(categoryName, BaseTest.platformType);

			clickProductPricingSection(BaseTest.platformType);
			clearCustom(unitPriceTextField, "productname", TIMEOUT, DriverManager.getMobileDriver());

			enterProductPriceIntoProductPriceTextField(unitprice);

			// Assert.fail();
			// BaseTest.getErrorLogger().error("Assertion fail");

			clickOnSaveIcon();

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product not created", e);
			throw e;
		}

	}

	public void newFractionalproductCreationWithMandatoryDetails(String productname, String productcode,String categoryName, String unit, int unitprice) {

		try {
			clickProductAddIcon();

			String productnameheadertext = getProductnameHeader(BaseTest.platformType);
			Assert.assertEquals(productnameheadertext, "Product Name");
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "product name validation happen successfully");

			enterProductNameIntoProductNameTextField(productname);

			String productcodeheadertext = getProductcodeHeader(BaseTest.platformType);
			Assert.assertEquals(productcodeheadertext, "Product Code");
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "product name validation happen successfully");

			enterProductCodeIntoProductcodeTextField(productcode);

			clickProductCategoryDropdown();
			// selectCategoryDropdownoption(categoryoption);
			enterPriceCatalogntoSearchiconField(categoryName);
			selectDropdownOption(categoryName, BaseTest.platformType);

			scrollToElementByAccessibilityId("Product Description", DriverManager.getMobileDriver());
			clickProductUnitDropdown();
			enterPriceCatalogntoSearchiconField(unit);
			selectDropdownOption(unit, BaseTest.platformType);

			clickProductPricingSection(BaseTest.platformType);

			enterProductPriceIntoProductPriceTextField(unitprice);

			// Assert.fail();
			// BaseTest.getErrorLogger().error("Assertion fail");

			clickOnSaveIcon();

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product not created", e);
			throw e;
		}

	}

	public void newTaxInclusiveproductCreationWithMandatoryDetails(String productname, String productcode,
			String categoryName, String taxGroup, int unitprice) {

		try {
			clickProductAddIcon();

			String productnameheadertext = getProductnameHeader(BaseTest.platformType);
			Assert.assertEquals(productnameheadertext, "Product Name");
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "product name validation happen successfully");

			enterProductNameIntoProductNameTextField(productname);

			String productcodeheadertext = getProductcodeHeader(BaseTest.platformType);
			Assert.assertEquals(productcodeheadertext, "Product Code");
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "product name validation happen successfully");

			enterProductCodeIntoProductcodeTextField(productcode);

			clickProductCategoryDropdown();
			// selectCategoryDropdownoption(categoryoption);
			enterPriceCatalogntoSearchiconField(categoryName);
			selectDropdownOption(categoryName, BaseTest.platformType);

			clickProductPricingSection(BaseTest.platformType);

			enterProductPriceIntoProductPriceTextField(unitprice);

			scrollToElementByAccessibilityId("Fixed Price", DriverManager.getMobileDriver());

			clickProductTaxGroupDropdown();

			enterPriceCatalogntoSearchiconField(taxGroup);
			selectDropdownOption(taxGroup, BaseTest.platformType);

			clickTaxInclusiveItemRadioBtn();

			// Assert.fail();
			// BaseTest.getErrorLogger().error("Assertion fail");

			clickOnSaveIcon();

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product not created", e);
			throw e;
		}

	}

	public void createProductWithImageEditRemoveImage(String productname, String Productcode, int unitprice) {
		try {

			clickProductAddIcon();

			uploadFile();
			String productnameheadertext = getProductnameHeader(BaseTest.platformType);
			Assert.assertEquals(productnameheadertext, "Product Name");
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "product name validation happen successfully");

			enterProductNameIntoProductNameTextField(productname);

			String productcodeheadertext = getProductcodeHeader(BaseTest.platformType);
			Assert.assertEquals(productcodeheadertext, "Product Code");
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "product name validation happen successfully");

			enterProductCodeIntoProductcodeTextField(Productcode);

			clickProductPricingSection(BaseTest.platformType);

			enterProductPriceIntoProductPriceTextField(unitprice);
			clickOnSaveIcon();

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product not created", e);
			throw e;
		}
	}

	public void deleteUploadedProductImage() {

		try {
			deletuploadedProductImage();
			clickOnYesIconOnImageDelete();
			//clickonModifierProductSaveBtn();
			clickOnSaveIcon();
			BaseTest.getLogger(ProductCreationPage.class).info(CLASS_NAME + "-" + "product image deleted successfully");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to delete uploaded product image", e);
			throw e;
		}

	}

	public void newproductCreationWithunitPriceMSPAndDiscountvalidation(String productname, String productcode,
			String categoryName, int unitprice, int MSP, String Discount) {

		try {
			clickProductAddIcon();

			String productnameheadertext = getProductnameHeader(BaseTest.platformType);
			Assert.assertEquals(productnameheadertext, "Product Name");
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "product name validation happen successfully");

			enterProductNameIntoProductNameTextField(productname);

			String productcodeheadertext = getProductcodeHeader(BaseTest.platformType);
			Assert.assertEquals(productcodeheadertext, "Product Code");
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "product name validation happen successfully");

			enterProductCodeIntoProductcodeTextField(productcode);

			clickProductCategoryDropdown();
			// selectCategoryDropdownoption(categoryoption);
			enterPriceCatalogntoSearchiconField(categoryName);
			selectDropdownOption(categoryName, BaseTest.platformType);

			clickProductPricingSection(BaseTest.platformType);

			enterProductPriceIntoProductPriceTextField(unitprice);

			// Enter MSP
			enterProductMSPPriceIntoProductPriceTextField(MSP);

			scrollToElementByAccessibilityId("Fixed Price", DriverManager.getMobileDriver());
			clickDiscountDropdown();
			enterPriceCatalogntoSearchiconField(Discount);
			selectDropdownOption(Discount, BaseTest.platformType);

			clickOnSaveIcon();

			String unitPriceAndMRPValidation = getUnitPriceAndMRPValidationErrorMsg();
			Assert.assertEquals(unitPriceAndMRPValidation,
					"Minimum Selling Price should be less than Unit price with Discount");
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "product unit price and MRP validation happen successfully");
			clickonModifierProductSaveBtn();

			clearCustom(minimumSellingPrice, "unit price", TIMEOUT, DriverManager.getMobileDriver());

			clickOnSaveIcon();

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product not created", e);
			throw e;
		}

	}

	public void newInActiveproductCreationWithMandatoryDetails(String productname, String productcode,
			String categoryName, int unitprice) {

		try {
			clickProductAddIcon();

			String productnameheadertext = getProductnameHeader(BaseTest.platformType);
			Assert.assertEquals(productnameheadertext, "Product Name");
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "product name validation happen successfully");

			enterProductNameIntoProductNameTextField(productname);

			String productcodeheadertext = getProductcodeHeader(BaseTest.platformType);
			Assert.assertEquals(productcodeheadertext, "Product Code");
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "product name validation happen successfully");

			enterProductCodeIntoProductcodeTextField(productcode);

			clickProductCategoryDropdown();
			// selectCategoryDropdownoption(categoryoption);
			enterPriceCatalogntoSearchiconField(categoryName);
			selectDropdownOption(categoryName, BaseTest.platformType);

			scrollToElementByAccessibilityId("Product Description", DriverManager.getMobileDriver());
			clickProductActiveRadioButton();

			clickProductPricingSection(BaseTest.platformType);

			enterProductPriceIntoProductPriceTextField(unitprice);

			// Assert.fail();
			// BaseTest.getErrorLogger().error("Assertion fail");

			clickOnSaveIcon();

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product not created", e);
			throw e;
		}

	}

	public void mandatoryFieldValidation(String productname) {

		try {
			clickProductAddIcon();
			clickOnSaveIcon();
			String productnameErrorMsg = getDuplicateProductCodeErrorMsg();
			Assert.assertEquals(productnameErrorMsg, "Please enter a product name");
			enterProductNameIntoProductNameTextField(productname);
			clickOnSaveIcon();
			String productCodeErrorMsg = getDuplicateProductCodeErrorMsg();
			Assert.assertEquals(productCodeErrorMsg, "Please enter a product code");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product not created", e);
			throw e;
		}

	}

	public String createServiceItemProduct(String productname, String productcode, int unitprice, String productype,
			String platform) throws Exception {
		if (platform.equalsIgnoreCase("android")) {

			clickProductAddIcon();
			String productnameheadertext = getProductnameHeader(BaseTest.platformType);
			Assert.assertEquals(productnameheadertext, "Product Name");
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "product name validation happen successfully");
			enterProductNameIntoProductNameTextField(productname);
			String productcodeheadertext = getProductcodeHeader(BaseTest.platformType);
			Assert.assertEquals(productcodeheadertext, "Product Code");
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "product name validation happen successfully");
			enterProductCodeIntoProductcodeTextField(productcode);
			String rawName = getAttributeValue(productNameTextField, DriverManager.getMobileDriver(), TIMEOUT, "text");
			try {
				scrollToElementByText("Parent Product", DriverManager.getMobileDriver());
				WebElement productTypeHeader = DriverManager.getMobileDriver()
						.findElement(By.xpath("//android.widget.TextView[@text='Product Type']"));
				String productTypeText = getAttributeValue(productTypeHeader, DriverManager.getMobileDriver(), TIMEOUT,
						"text");
				Assert.assertEquals(productTypeText, "Product Type");
				BaseTest.getLogger(ProductCreationPage.class)
						.info(CLASS_NAME + "-" + "Product Type header validation happen successfully");
				waitForElementVisibility(productTypeDropDown, TIMEOUT, DriverManager.getMobileDriver());
				clickCustom(productTypeDropDown, "Product Type Drop Down", TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(ProductCreationPage.class)
						.info(CLASS_NAME + "-" + "Product Type Drop Down clicked successfully");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Product Type Drop Down not clicked", e.getMessage());
				throw e;
			}
			try {
				waitForElementVisibility(serviceItemOption, TIMEOUT, DriverManager.getMobileDriver());
				clickCustom(serviceItemOption, "Raw Material Option", TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(ProductCreationPage.class)
						.info(CLASS_NAME + "-" + "Raw Material Option clicked successfully");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Raw Material not clicked", e.getMessage());
				throw e;
			}

			clickProductPricingSection(BaseTest.platformType);
			enterProductPriceIntoProductPriceTextField(unitprice);
			clickOnSaveIcon();
			return rawName;
		}

		else

		{
			clickProductAddIcon();
			String productnameheadertext = getProductnameHeader(BaseTest.platformType);
			Assert.assertEquals(productnameheadertext, "Product Name");
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "product name validation happen successfully");
			enterProductNameIntoProductNameTextField(productname);
			String productcodeheadertext = getProductcodeHeader(BaseTest.platformType);
			Assert.assertEquals(productcodeheadertext, "Product Code");

			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "product name validation happen successfully");
			enterProductCodeIntoProductcodeTextField(productcode);
			String rawName = getAttributeValue(productNameTextField, DriverManager.getMobileDriver(), TIMEOUT, "text");
			try {
				returnEle.click();
				clickCustom(productTypeDropDown, "Product Type Drop Down", TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(ProductCreationPage.class)
						.info(CLASS_NAME + "-" + "Product Type Drop Down clicked successfully");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Product Type Drop Down not clicked", e.getMessage());
				throw e;
			}
			try {
				enterDataIntoProducttypeSearchBar(productype);
				selectProdutType(productype);

				BaseTest.getLogger(ProductCreationPage.class)
						.info(CLASS_NAME + "-" + "Raw Material Option clicked successfully");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Raw Material not clicked", e.getMessage());
				throw e;
			}
			clickProductPricingSection(BaseTest.platformType);
			enterProductPriceIntoProductPriceTextField(unitprice);
			clickOnSaveIcon();
			return rawName;

		}
	}

	public void newGSTexemptedproductCreationWithMandatoryDetails(String productname, String productcode,
			String categoryName, String taxGroup, int unitprice) {

		try {
			clickProductAddIcon();

			String productnameheadertext = getProductnameHeader(BaseTest.platformType);
			Assert.assertEquals(productnameheadertext, "Product Name");
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "product name validation happen successfully");

			enterProductNameIntoProductNameTextField(productname);

			String productcodeheadertext = getProductcodeHeader(BaseTest.platformType);
			Assert.assertEquals(productcodeheadertext, "Product Code");
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "product name validation happen successfully");

			enterProductCodeIntoProductcodeTextField(productcode);

			clickProductCategoryDropdown();
			// selectCategoryDropdownoption(categoryoption);
			enterPriceCatalogntoSearchiconField(categoryName);
			selectDropdownOption(categoryName, BaseTest.platformType);

			clickProductPricingSection(BaseTest.platformType);

			enterProductPriceIntoProductPriceTextField(unitprice);

			scrollToElementByAccessibilityId("Fixed Price", DriverManager.getMobileDriver());

			clickProductTaxGroupDropdown();

			enterPriceCatalogntoSearchiconField(taxGroup);
			selectDropdownOption(taxGroup, BaseTest.platformType);

			// clickTaxInclusiveItemRadioBtn();

			// Assert.fail();
			// BaseTest.getErrorLogger().error("Assertion fail");

			clickOnSaveIcon();

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product not created", e);
			throw e;
		}

	}

	public String createMetricItemProduct(String productname, String productcode, int unitprice, String platform)
			throws Exception {

		clickProductAddIcon();
		String productnameheadertext = getProductnameHeader(BaseTest.platformType);
		Assert.assertEquals(productnameheadertext, "Product Name");
		BaseTest.getLogger(ProductCreationPage.class)
				.info(CLASS_NAME + "-" + "product name validation happen successfully");
		enterProductNameIntoProductNameTextField(productname);
		String productcodeheadertext = getProductcodeHeader(BaseTest.platformType);
		Assert.assertEquals(productcodeheadertext, "Product Code");
		BaseTest.getLogger(ProductCreationPage.class)
				.info(CLASS_NAME + "-" + "product name validation happen successfully");
		enterProductCodeIntoProductcodeTextField(productcode);
		String rawName = getAttributeValue(productNameTextField, DriverManager.getMobileDriver(), TIMEOUT, "text");
		try {
			scrollToElementByText("Parent Product", DriverManager.getMobileDriver());
			WebElement productTypeHeader = DriverManager.getMobileDriver()
					.findElement(By.xpath("//android.widget.TextView[@text='Product Type']"));
			String productTypeText = getAttributeValue(productTypeHeader, DriverManager.getMobileDriver(), TIMEOUT,
					"text");
			Assert.assertEquals(productTypeText, "Product Type");
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "Product Type header validation happen successfully");
			waitForElementVisibility(productTypeDropDown, TIMEOUT, DriverManager.getMobileDriver());
			clickCustom(productTypeDropDown, "Product Type Drop Down", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "Product Type Drop Down clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Product Type Drop Down not clicked", e.getMessage());
			throw e;
		}
		try {
			waitForElementVisibility(metricItemOption, TIMEOUT, DriverManager.getMobileDriver());
			clickCustom(metricItemOption, "Raw Material Option", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "metricItemOption Option clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "metricItemOption not clicked", e.getMessage());
			throw e;
		}

		clickProductPricingSection(BaseTest.platformType);
		enterProductPriceIntoProductPriceTextField(unitprice);
		clickOnSaveIcon();
		return rawName;
	}

	public void tapBelowSelectvariantElement(By locator, int offset) {

		AppiumDriver driver = DriverManager.getMobileDriver();

		// STEP 1: Scroll until the element is visible
		scrollIntoViewById(locator);

		/*
		 * // STEP 2: Find the element after scroll WebElement element =
		 * driver.findElement(locator);
		 * 
		 * // Get element position & size int startX = element.getLocation().getX(); int
		 * startY = element.getLocation().getY(); int width =
		 * element.getSize().getWidth(); int height = element.getSize().getHeight();
		 * 
		 * // Calculate tap point (center X, below element Y) int tapX = startX + (width
		 * / 2); int tapY = startY + height + offset;
		 * 
		 * System.out.println("Tapping at: X=" + tapX + ", Y=" + tapY);
		 * 
		 * // STEP 3: Perform tap PointerInput finger = new
		 * PointerInput(PointerInput.Kind.TOUCH, "finger"); Sequence tap = new
		 * Sequence(finger, 1);
		 * 
		 * tap.addAction(finger.createPointerMove(Duration.ZERO,
		 * PointerInput.Origin.viewport(), tapX, tapY));
		 * tap.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg())
		 * );
		 * tap.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
		 * 
		 * driver.perform(Arrays.asList(tap));
		 */

		WebElement element = driver.findElement(locator);
		int startX = element.getLocation().getX() + element.getSize().getWidth() / 2;
		int startY = element.getLocation().getY() + element.getSize().getHeight() + 20; // offset below

		PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
		Sequence tap = new Sequence(finger, 1);

		tap.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, startY));
		tap.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
		tap.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

		driver.perform(Arrays.asList(tap));

	}

	public void scrollIntoViewById(By id) {

		AppiumDriver driver = DriverManager.getMobileDriver();

		try {
			driver.findElement(
					AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView("
							+ "new UiSelector().resourceId(\"" + id + "\"));"));
		} catch (Exception e) {
			swipeUp(driver); // fallback
		}
	}

	public void swipeUp(AppiumDriver driver) {

		int width = driver.manage().window().getSize().getWidth();
		int height = driver.manage().window().getSize().getHeight();

		int startX = width / 2;
		int startY = (int) (height * 0.75); // bottom of screen
		int endY = (int) (height * 0.25); // top of screen

		PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
		Sequence swipe = new Sequence(finger, 1);

		swipe.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, startY));
		swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
		swipe.addAction(finger.createPointerMove(Duration.ofMillis(800), PointerInput.Origin.viewport(), startX, endY));
		swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

		driver.perform(Arrays.asList(swipe));
	}

	public void scrollToAndTapSelectVariant() {
		AppiumDriver driver = DriverManager.getMobileDriver();
		int maxScrolls = 5;
		int scrollCount = 0;

		while (scrollCount < maxScrolls) {
			try {
				// Locate button by visible text
				WebElement selectVariantButton = driver
						.findElement(By.xpath("//android.widget.Button[@text='SELECT VARIANT']"));
				if (selectVariantButton.isDisplayed()) {
					selectVariantButton.click();
					System.out.println("SELECT VARIANT button clicked!");
					return;
				}
			} catch (Exception e) {
				// Swipe up using W3C Actions API
				Dimension size = driver.manage().window().getSize();
				int startX = size.width / 2;
				int startY = (int) (size.height * 0.8);
				int endY = (int) (size.height * 0.2);

				PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
				Sequence swipe = new Sequence(finger, 1);

				swipe.addAction(
						finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, startY));
				swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
				swipe.addAction(
						finger.createPointerMove(Duration.ofMillis(500), PointerInput.Origin.viewport(), startX, endY));
				swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

				driver.perform(Arrays.asList(swipe));
			}
			scrollCount++;
		}

		throw new RuntimeException("SELECT VARIANT button not found after scrolling.");
	}

	public void addVariantsToMetricProduct(String optionName, String OptionValue) {
		String text = optionName + "-" + OptionValue;
		clickAttributeSection(BaseTest.platformType);
		// scrollToElementByText("Return Allowed", DriverManager.getMobileDriver());
		// tapBelowSelectvariantElement(By.id("cloud.effiasoft.justbillingstd:id/ll_product_active"),
		// 100);
		scrollToAndTapSelectVariant();
		clickOnVariantAddicon();

		scrollToElementByText(text, DriverManager.getMobileDriver());

		clickOnlastVariantOption();

		clickOnVariantSaveIcon();

		clickOnVariantSaveIcon();

		clickOnSaveIcon();
	}

	public void addVariantsToMetricProductAndMapPrice(String optionName, String OptionValue, int unitprice) {
		String text = optionName + "-" + OptionValue;
		clickAttributeSection(BaseTest.platformType);
		// scrollToElementByText("Return Allowed", DriverManager.getMobileDriver());
		// tapBelowSelectvariantElement(By.id("cloud.effiasoft.justbillingstd:id/ll_product_active"),
		// 100);
		scrollToAndTapSelectVariant();
		clickOnVariantAddicon();

		scrollToElementByText(text, DriverManager.getMobileDriver());

		clickOnlastVariantOption();

		clickOnVariantSaveIcon();

		clickOnVariantSaveIcon();

		clickProductPricingSection(BaseTest.platformType);
		enterProductPriceIntoProductPriceTextField(unitprice);
		clickOnSaveIcon();
	}

	public void addVariantsToMetricProductThenUnmapThenSave(String optionName, String OptionValue, int unitprice) {
		String text = optionName + "-" + OptionValue;
		clickAttributeSection(BaseTest.platformType);
		// scrollToElementByText("Return Allowed", DriverManager.getMobileDriver());
		// tapBelowSelectvariantElement(By.id("cloud.effiasoft.justbillingstd:id/ll_product_active"),
		// 100);
		scrollToAndTapSelectVariant();
		clickOnVariantAddicon();

		scrollToElementByText(text, DriverManager.getMobileDriver());

		clickOnlastVariantOption();

		clickOnVariantSaveIcon();

		clickOnVariantSaveIcon();
		scrollToAndTapSelectVariant();
		unMapVariantOption();
		clickOnVariantSaveIcon();

		clickProductPricingSection(BaseTest.platformType);
		enterProductPriceIntoProductPriceTextField(unitprice);
		clickOnSaveIcon();
	}

	public void addVariantsToMetricProductThenUnmappingThenSave(String optionName, String OptionValue, int unitprice) {
		String text = optionName + "-" + OptionValue;
		clickAttributeSection(BaseTest.platformType);
		// scrollToElementByText("Return Allowed", DriverManager.getMobileDriver());
		// tapBelowSelectvariantElement(By.id("cloud.effiasoft.justbillingstd:id/ll_product_active"),
		// 100);
		scrollToAndTapSelectVariant();
		clickOnVariantAddicon();

		scrollToElementByText(text, DriverManager.getMobileDriver());

		clickOnlastVariantOption();

		clickOnVariantSaveIcon();

		clickOnVariantSaveIcon();
		clickProductPricingSection(BaseTest.platformType);
		clickAttributeSection(BaseTest.platformType);
		scrollToAndTapSelectVariant();
		// unMapVariantOption();
		clickOnVariantAddicon();
		scrollToElementByText(text, DriverManager.getMobileDriver());
		clickOnlastVariantOption();

		clickOnVariantSaveIcon();
		clickOnBackIconInProductPreview();
		clickProductPricingSection(BaseTest.platformType);
		enterProductPriceIntoProductPriceTextField(unitprice);
		clickOnSaveIcon();
	}

	// created by vivek on 17/12/25
	public void clickOnQuickAddProdSaveIcon() {
		clickCustom(quickProdSaveButton, "quick product save icon", TIMEOUT, DriverManager.getMobileDriver());
		BaseTest.getLogger(ProductCreationPage.class)
				.info(CLASS_NAME + "-" + "quick product save icon clicked successfully");
	}

	// created by vivek on 17/12/25
	public void purchaseProductCreationWithMandatoryDetails(String productname, String productcode, int unitprice,
			String pricecatalogName) {
		try {

			String productnameheadertext = getProductnameHeader(BaseTest.platformType);
			Assert.assertEquals(productnameheadertext, "Product Name");
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "product name validation happen successfully");

			enterProductNameIntoProductNameTextField(productname);

			String productcodeheadertext = getProductcodeHeader(BaseTest.platformType);
			Assert.assertEquals(productcodeheadertext, "Product Code");
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "product name validation happen successfully");

			enterProductCodeIntoProductcodeTextField(productcode);

			clickProductPricingSection(BaseTest.platformType);

			clickPriceCatalogDropdown();
			clickOnPriceCatelogSearchbar();
			enterPriceCatalogntoSearchiconField(pricecatalogName);
			clickOnSearchedPriceCatelog(pricecatalogName, BaseTest.platformType);

			enterProductPriceIntoProductPriceTextField(unitprice);

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product not created", e);
			throw e;
		}
	}

	// Created by Vivek on 17/12/25
	public void clickOnAlertOkButton() throws Exception {
		try {
			waitForElementVisibility(alertOkButton, TIMEOUT, DriverManager.getMobileDriver());
			clickCustom(alertOkButton, "Alert Ok button", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "Alert OK button clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click OK Alert button", e.getMessage());
			throw e;
		}
	}
	
	// Created by Vivek on 30/12/25
	public void createRawMaterialProductWithPurchasePrice(String productname, String productcode,int unitprice,String productType, String pricecatalogName) {
		try {
			clickProductAddIcon();

			String productnameheadertext = getProductnameHeader(BaseTest.platformType);
			Assert.assertEquals(productnameheadertext, "Product Name");
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "product name validation happen successfully");

			enterProductNameIntoProductNameTextField(productname);

			String productcodeheadertext = getProductcodeHeader(BaseTest.platformType);
			Assert.assertEquals(productcodeheadertext, "Product Code");
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "product name validation happen successfully");

			enterProductCodeIntoProductcodeTextField(productcode);
			
			try {
				scrollToElementByText("Parent Product", DriverManager.getMobileDriver());
				WebElement productTypeHeader = DriverManager.getMobileDriver().findElement(By.xpath("//android.widget.TextView[@text='Product Type']"));
				String productTypeText = getAttributeValue(productTypeHeader, DriverManager.getMobileDriver(), TIMEOUT,"text");
				Assert.assertEquals(productTypeText, "Product Type");
				BaseTest.getLogger(ProductCreationPage.class).info(CLASS_NAME + "-" + "Product Type header validation happen successfully");
				waitForElementVisibility(productTypeDropDown, TIMEOUT, DriverManager.getMobileDriver());
				clickCustom(productTypeDropDown, "Product Type Drop Down", TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(ProductCreationPage.class).info(CLASS_NAME + "-" + "Product Type Drop Down clicked successfully");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Product Type Drop Down not clicked", e.getMessage());
				throw e;
			}
			
			try {
				waitForElementVisibility(rawMaterialOption, TIMEOUT, DriverManager.getMobileDriver());
				clickCustom(rawMaterialOption, "Raw Material Option", TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(ProductCreationPage.class).info(CLASS_NAME + "-" + "Raw Material Option clicked successfully");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Raw Material not clicked", e.getMessage());
				throw e;
			}

			clickProductPricingSection(BaseTest.platformType);

			clickPriceCatalogDropdown();
			clickOnPriceCatelogSearchbar();
			enterPriceCatalogntoSearchiconField(pricecatalogName);
			clickOnSearchedPriceCatelog(pricecatalogName, BaseTest.platformType);

			enterProductPriceIntoProductPriceTextField(unitprice);

			clickOnSaveIcon();

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product not created", e);
			throw e;
		}
	}
	
	// Created by Vivek on 30/12/25
	public void createFractionalProductWithPurchasePrice(String productname, String productcode,int unitprice,String unit, String pricecatalogName) {
		try {
			clickProductAddIcon();

			String productnameheadertext = getProductnameHeader(BaseTest.platformType);
			Assert.assertEquals(productnameheadertext, "Product Name");
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "product name validation happen successfully");

			enterProductNameIntoProductNameTextField(productname);

			String productcodeheadertext = getProductcodeHeader(BaseTest.platformType);
			Assert.assertEquals(productcodeheadertext, "Product Code");
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "product name validation happen successfully");

			enterProductCodeIntoProductcodeTextField(productcode);
			
			clickProductUnitDropdown();
			enterPriceCatalogntoSearchiconField(unit);
			selectDropdownOption(unit, BaseTest.platformType);

			clickProductPricingSection(BaseTest.platformType);

			clickPriceCatalogDropdown();
			clickOnPriceCatelogSearchbar();
			enterPriceCatalogntoSearchiconField(pricecatalogName);
			clickOnSearchedPriceCatelog(pricecatalogName, BaseTest.platformType);

			enterProductPriceIntoProductPriceTextField(unitprice);

			clickOnSaveIcon();

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product not created", e);
			throw e;
		}
	}
	
	// Created by Vivek on 30/12/25
	public void createVariantProductWithPurchasePrice(String productname, String productcode,int unitprice,String productType, String pricecatalogName) {
		try {
			clickProductAddIcon();

			String productnameheadertext = getProductnameHeader(BaseTest.platformType);
			Assert.assertEquals(productnameheadertext, "Product Name");
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "product name validation happen successfully");

			enterProductNameIntoProductNameTextField(productname);

			String productcodeheadertext = getProductcodeHeader(BaseTest.platformType);
			Assert.assertEquals(productcodeheadertext, "Product Code");
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "product name validation happen successfully");

			enterProductCodeIntoProductcodeTextField(productcode);
			
			try {
				scrollToElementByText("Parent Product", DriverManager.getMobileDriver());
				WebElement productTypeHeader = DriverManager.getMobileDriver().findElement(By.xpath("//android.widget.TextView[@text='Product Type']"));
				String productTypeText = getAttributeValue(productTypeHeader, DriverManager.getMobileDriver(), TIMEOUT,"text");
				Assert.assertEquals(productTypeText, "Product Type");
				BaseTest.getLogger(ProductCreationPage.class).info(CLASS_NAME + "-" + "Product Type header validation happen successfully");
				waitForElementVisibility(productTypeDropDown, TIMEOUT, DriverManager.getMobileDriver());
				clickCustom(productTypeDropDown, "Product Type Drop Down", TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(ProductCreationPage.class).info(CLASS_NAME + "-" + "Product Type Drop Down clicked successfully");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Product Type Drop Down not clicked", e.getMessage());
				throw e;
			}
			
			try {
				waitForElementVisibility(metricItemOption, TIMEOUT, DriverManager.getMobileDriver());
				clickCustom(metricItemOption, "Metric Product Option", TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(ProductCreationPage.class).info(CLASS_NAME + "-" + "Metric Product Option clicked successfully");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Metric Product not clicked", e.getMessage());
				throw e;
			}

			clickProductPricingSection(BaseTest.platformType);

			clickPriceCatalogDropdown();
			clickOnPriceCatelogSearchbar();
			enterPriceCatalogntoSearchiconField(pricecatalogName);
			clickOnSearchedPriceCatelog(pricecatalogName, BaseTest.platformType);

			enterProductPriceIntoProductPriceTextField(unitprice);

			clickOnSaveIcon();

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product not created", e);
			throw e;
		}
	}
	
	// Created by Vivek on 30/12/25
	public void addVariantsToMetricProductAndMapPurchasesPrice(String optionName, String OptionValue, String pricecatalogName,int unitprice) {
		String text = optionName + "-" + OptionValue;
		clickAttributeSection(BaseTest.platformType);
		// scrollToElementByText("Return Allowed", DriverManager.getMobileDriver());
		// tapBelowSelectvariantElement(By.id("cloud.effiasoft.justbillingstd:id/ll_product_active"),
		// 100);
		scrollToAndTapSelectVariant();
		clickOnVariantAddicon();

		scrollToElementByText(text, DriverManager.getMobileDriver());

		clickOnlastVariantOption();

		clickOnVariantSaveIcon();

		clickOnVariantSaveIcon();
		
		clickProductPricingSection(BaseTest.platformType);

		clickPriceCatalogDropdown();
		clickOnPriceCatelogSearchbar();
		enterPriceCatalogntoSearchiconField(pricecatalogName);
		clickOnSearchedPriceCatelog(pricecatalogName, BaseTest.platformType);
		enterProductPriceIntoProductPriceTextField(unitprice);
		clickOnSaveIcon();
	}
	public void clickUnitDropdown() {
		try {
			clickCustom(unitDropdown, " Dropdown", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCreationPage.class).info(CLASS_NAME + "-" + "Brand Dropdown clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click Brand Dropdown", e);
			throw e;
		}
	}
	public void productCreationForUnit(String productname, String productcode, int unitprice, String categoryoption,
			String Unitoption) {
		clickProductAddIcon();
 
		String productnameheadertext = getProductnameHeader(BaseTest.platformType);
		Assert.assertEquals(productnameheadertext, "Product Name");
		BaseTest.getLogger(ProductCreationPage.class)
				.info(CLASS_NAME + "-" + "product name validation happen successfully");
 
		enterProductNameIntoProductNameTextField(productname);
 
		String productcodeheadertext = getProductcodeHeader(BaseTest.platformType);
		Assert.assertEquals(productcodeheadertext, "Product Code");
		BaseTest.getLogger(ProductCreationPage.class)
				.info(CLASS_NAME + "-" + "product name validation happen successfully");
 
		enterProductCodeIntoProductcodeTextField(productcode);
 
		clickProductCategoryDropdown();
		// selectCategoryDropdownoption(categoryoption);
		enterPriceCatalogntoSearchiconField(categoryoption);
		selectDropdownOption(categoryoption, BaseTest.platformType);
 
		scrollToElementByText("Department", DriverManager.getMobileDriver());
		clickUnitDropdown();
		// selectBrandDropdownoption(brandoption);
		enterPriceCatalogntoSearchiconField(Unitoption);
		selectDropdownOption(Unitoption, BaseTest.platformType);
 
	}
	
	//Created By Debasish on 18/02/2026
	public void newproductCreationWithMandatoryDetailsAndWithDepartment(String productname, String productcode, String categoryName,
			String departmentoption,int unitprice) {

		try {
			clickProductAddIcon();

			String productnameheadertext = getProductnameHeader(BaseTest.platformType);
			Assert.assertEquals(productnameheadertext, "Product Name");
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "product name validation happen successfully");

			enterProductNameIntoProductNameTextField(productname);

			String productcodeheadertext = getProductcodeHeader(BaseTest.platformType);
			Assert.assertEquals(productcodeheadertext, "Product Code");
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "product name validation happen successfully");

			enterProductCodeIntoProductcodeTextField(productcode);

			clickProductCategoryDropdown();
			// selectCategoryDropdownoption(categoryoption);
			enterPriceCatalogntoSearchiconField(categoryName);
			selectDropdownOption(categoryName, BaseTest.platformType);

			scrollToElementByAccessibilityId("Product Description", DriverManager.getMobileDriver());
			clickProductDepartmentDropdown();
			// selectDepartmentDropdownoption(departmentoption);
			enterPriceCatalogntoSearchiconField(departmentoption);
			selectDropdownOption(departmentoption, BaseTest.platformType);
			
			clickProductPricingSection(BaseTest.platformType);

			enterProductPriceIntoProductPriceTextField(unitprice);

			// Assert.fail();
			// BaseTest.getErrorLogger().error("Assertion fail");

			clickOnSaveIcon();

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product not created", e);
			throw e;
		}

	}
	
	

}
