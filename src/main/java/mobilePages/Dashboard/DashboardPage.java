package mobilePages.Dashboard;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.time.Duration;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.support.PageFactory;

import commonClass.ExcelUtils;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import mobilePages.Transaction.Invoices.InvoiceBillingPage;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class DashboardPage extends WebDriverUtility {

	String CLASS_NAME = Thread.currentThread().getStackTrace()[1].getClassName();

	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Invoice']")
	@iOSXCUITFindBy(xpath = "//XCUIElementTypeScrollView/XCUIElementTypeOther[1]/XCUIElementTypeOther[3]/XCUIElementTypeOther[1]/XCUIElementTypeOther[1]/XCUIElementTypeButton")
	private WebElement invoiceText;

	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Order']")
	@iOSXCUITFindBy(xpath = "//XCUIElementTypeScrollView/XCUIElementTypeOther[1]/XCUIElementTypeOther[3]/XCUIElementTypeOther[1]/XCUIElementTypeOther[2]/XCUIElementTypeButton")
	private WebElement orderText;

	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Purchase']")
	@iOSXCUITFindBy(xpath = "//XCUIElementTypeScrollView/XCUIElementTypeOther[1]/XCUIElementTypeOther[3]/XCUIElementTypeOther[1]/XCUIElementTypeOther[3]/XCUIElementTypeButton")
	private WebElement purchaseText;

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/imgLeftMenu")
	@iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='iconsMenuDark']")
	private WebElement menuIcon;
	@AndroidFindBy(xpath = "(//android.widget.LinearLayout/child::android.widget.ImageView)[3]")
	private WebElement dashboardInvoiceIcon;

	// Menu Elements list

	// Invoice feature
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Invoices']")
	@iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Invoices']")
	private WebElement menuInvoiceFeature;

	// Purchase Feature
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Purchases']")
	@iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Purchases']")
	private WebElement menuPurchaseFeature;
	String purchaseFeatureText = "Purchases";

	// Order Feature
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Orders']")
	@iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Orders']")
	private WebElement menuOrdersFeature;

	// DineIn Feature
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Dine-In']")
	private WebElement menuDineInFeature;

	// Estimations Feature
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Estimations']")
	@iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Estimations\"]")
	private WebElement menuEstimationsFeature;
	String estimationText = "Estimations";

	@iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"TRANSACTIONS\"]")
	private WebElement transactionModule;
	String transactionText = "TRANSACTIONS";

	// SalesReturns feature
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Sales Returns']")
	@iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Sales Returns\"]")
	private WebElement menuSalesReturnsFeature;

	// Expense feature
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Expenses']")
	@iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Expenses\"]")
	private WebElement expenseFeature;
	String expenseFeatureText = "Expenses";

	// Kitchen order feature
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Kitchen orders']")
	@iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Kitchen orders\"]")
	private WebElement kitchenOrderFeature;
	String kitchenOrderFeatureText = "Kitchen orders";

	// delivery orders
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Delivery Orders']")
	@iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Delivery orders\"]")
	private WebElement deliveryOrders;
	String deliveryOrderFeature = "Delivery orders";

	// product feature
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Products']")
	@iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Products']")
	private WebElement productFeature;
	String productTextInMenu = "Products";

	// Timeout
	String TIMEOUT = new PropertyFileUtility().getPropertyFileData("timeout", IpathConstant.propertyFIlepath);

	// Importdate feature
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Import Data']")
	private WebElement importDataFeature;
	String importDataTextInMenu = "Import Data";

	// Product Category Feature
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Product Categories']")
	@iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Product Categories\"]")
	private WebElement productCategoryFeature;
	String productCategoryFeatureText = "Product Categories";

	// Product Brand Feature
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Product Brands']")
	@iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Product Categories\"]")
	private WebElement productBrandFeature;
	String productBrandFeatureText = "Product Brands";

	// Department feature
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Departments']")
	@iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Departments\"]")
	private WebElement departmentsFeature;
	String departmentsFeatureText = "Departments";

	// Customer Feature
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Customers']")
	@iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Customers']")
	private WebElement customersFeature;
	String customerFeatureText = "Customers";

	// Supplier Feature
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Suppliers']")
	@iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Suppliers']")
	private WebElement suppliersFeature;
	String suppliersFeatureText = "Suppliers";

	// TaxRates Feature
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Tax Rates']")
	private WebElement taxRatesFeature;
	String taxRatesFeatureText = "Tax Rates";

	// Tax Group Feature
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Tax Groups']")
	private WebElement taxGroupsFeature;
	String taxGroupsFeatureText = "Tax Groups";

	// Disocunt feature
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Discount']")
	private WebElement discountFeature;
	String discountFeatureText = "Discount";

	// Unit feature
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Units']")
	private WebElement unitsFeature;
	String unitsFeatureText = "Units";

	// Agent feature
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Agents']")
	@iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Agents\"]")
	private WebElement agentsFeature;
	String agentsFeatureText = "Agents";

	// Booking feature
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Bookings']")
	private WebElement bookingsFeature;
	String bookingsFeatureText = "Bookings";

	// Tables feature
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Tables']")
	private WebElement tablesFeature;
	String tablesFeatureText = "Tables";

	// variant master feature
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Variants Master']")
	private WebElement variantMasterFeature;
	String variantMasterFeatureText = "Variants Master";

	// price catalog master feature
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Price Catalog']")
	private WebElement priceCatalogFeature;
	String priceCatalogFeatureText = "Price Catalog";

	// signout
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/tvLogout")

	@iOSXCUITFindBy(xpath = "//XCUIElementTypeApplication[@name=\"JustBilling\"]/XCUIElementTypeWindow[1]/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther[3]/XCUIElementTypeOther/XCUIElementTypeOther[2]/XCUIElementTypeButton")
	private WebElement logoutBtn;
	String logOutText = "Logout";

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/fbPositive")
	@iOSXCUITFindBy(xpath = "//XCUIElementTypeApplication[@name=\"JustBilling\"]/XCUIElementTypeWindow[1]/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther[2]/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeButton[2]")
	private WebElement yesText;

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/fbPositive")
	@iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Yes']")
	private WebElement popupYesBtn;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/fbNegative")
	private WebElement popupNoBtn;

	// Inventory Adjustment
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Inventory Adjustments']")
	@iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Inventory Adjustments']")
	private WebElement inventoryFeature;
	String inventoryFeatureText = "Inventory Adjustments";

	// Production
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Production']")
	@iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Production\"]")
	private WebElement productionFeature;
	String productionText = "Production";

	// Reports
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Wallet Amount By Customer']")
	private WebElement walletAmountByCustomer;
	String walletAmntByCustomerFeatureText = "Wallet Amount By Customer";

	@AndroidFindBy(xpath = "//android.widget.TextView[@resource-id=\"cloud.effiasoft.justbillingstd:id/lblListItem\" and @text=\"Cancel Order Analysis Report\"]")
	private WebElement cancelOrderAnalysisReport;
	String cancelOrderAnalysisReportFeatureText = "Cancel Order Analysis Report";

	// sync
	@AndroidFindBy(xpath = "//android.widget.ImageView[@resource-id=\"cloud.effiasoft.justbillingstd:id/imgViewCompanyLogo\"]")
	private WebElement sync;

	// usermanagement
	@AndroidFindBy(xpath = "//android.widget.TextView[@resource-id=\"cloud.effiasoft.justbillingstd:id/lblListItem\" and @text=\"User Management\"]")
	@iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='User Management']")
	private WebElement userManagement;
	String userManagementFeatureText = "User Management";

	@iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Done']")
	private WebElement doneButton;

	@iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Inventory setup wizard']")
	private WebElement inventorySetup;
	String inventorySetupText = "Inventory setup wizard";

	// Priyanka Z 8-1-2026
	@AndroidFindBy(xpath = "//android.widget.ImageView[@resource-id=\"cloud.effiasoft.justbillingstd:id/imgSettings\"]")
	private WebElement appSettings;
	
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Add Expenses']")
	private WebElement addExpenseButton;

	public DashboardPage() {

		PageFactory.initElements(new AppiumFieldDecorator(DriverManager.getMobileDriver()), this);

	}
	
	
	
	public void clickOnAddExpenseButton() {

		try {
			clickCustom(addExpenseButton, "addExpenseButton", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(DashboardPage.class).info(CLASS_NAME + "-" + "successfully clicked addExpenseButton");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click addExpenseButton", e);
			throw e;
		}

	}

	public void clickDeliveryOrderFeature() {
		try {
			scrollByText(deliveryOrderFeature, DriverManager.getMobileDriver(), BaseTest.platform);
			BaseTest.getLogger(DashboardPage.class).info("scroll to delivery order feature");
			clickCustom(deliveryOrders, "delivery order", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(DashboardPage.class)
					.info(CLASS_NAME + "-" + "delivery order feature clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click delivery order feature", e);
			throw e;
		}
	}

	public void clickOnMenu() {

		try {
			clickCustom(menuIcon, "menu icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(DashboardPage.class).info(CLASS_NAME + "-" + "successfully clicked menu icon");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click menu icon", e);
			throw e;
		}

	}

	public void clickOnDoneButton() {

		try {
			clickCustom(doneButton, "done icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(DashboardPage.class).info(CLASS_NAME + "-" + "successfully clicked menu icon");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click menu icon", e);
			throw e;
		}

	}

	public void clickOnSync() {
		try {
			clickCustom(sync, "sync", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(DashboardPage.class).info("successfully clicked sync");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click sync ", e);
			throw e;
		}

		// waitForElementVisibility(dataSync, timeout, DriverManager.getMobileDriver());

	}

	public void clickOnInvoice() {

		try {

			clickCustom(invoiceText, "Invoice icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(DashboardPage.class).info(CLASS_NAME + "-" + "successfully clicked Invoice icon");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click invoice  ", e);
			throw e;
		}

	}

	public void clickOnDineInFeature() {

		try {
			clickCustom(menuDineInFeature, "menuDineInFeature", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(DashboardPage.class).info(CLASS_NAME + "-" + "successfully clicked menuDineInFeature");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click DineIn feature  ", e);
			throw e;
		}

	}

	public void clickOnOrder() {

		try {
			clickCustom(orderText, "order icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(DashboardPage.class).info(CLASS_NAME + "-" + "successfully clicked order icon");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click Order feature  ", e);
			throw e;
		}

	}

	public void clickAgentsFeature() {
		try {
			// scrollByText(AgentsFeatureText,
			// DriverManager.getMobileDriver(),BaseTest.platform);
			scrollUntilVisible(DriverManager.getMobileDriver(), agentsFeature, 10);
			BaseTest.getLogger(DashboardPage.class).info("scroll to agnets feature");
			clickCustom(agentsFeature, "products", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(DashboardPage.class).info("Agents clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click agents feature", e);
			throw e;
		}
	}

	// Priyanka Z --->2-1-2026
	public void clickDiscountFeature() {
		try {
			scrollUntilVisible(DriverManager.getMobileDriver(), discountFeature, 10);
			BaseTest.getLogger(DashboardPage.class).info("scroll to discount feature");
			clickCustom(discountFeature, "discount", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(DashboardPage.class).info("discount feature clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click discount feature", e);
			throw e;
		}
	}

	public void clickOnPurchase() {

		try {

			clickCustom(purchaseText, "Purchase icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(DashboardPage.class).info(CLASS_NAME + "-" + "successfully clicked Purchase icon");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click purchase feature  ", e);
			throw e;
		}

	}

	public void clickOnProductFeature(String platformType) {
		if (platformType.equalsIgnoreCase("android")) {

			try {
				scrollUntilVisible(DriverManager.getMobileDriver(), productFeature, 10);
				// scrollToElementByText(producttextinmenu, DriverManager.getMobileDriver());
				BaseTest.getLogger(DashboardPage.class).info("scroll to product feature");
				clickCustom(productFeature, "products", TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(DashboardPage.class).info(CLASS_NAME + "-" + "product feature clicked successfully");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click product feature  ", e);
				throw e;
			}
		} else {
			try {

				scrollByText(productTextInMenu, DriverManager.getMobileDriver(), BaseTest.platform);
				BaseTest.getLogger(DashboardPage.class).info("scroll to product feature");
				clickCustom(productFeature, "products", TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(DashboardPage.class).info(CLASS_NAME + "-" + "product feature clicked successfully");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click product feature  ", e);
				throw e;
			}

		}

	}

	public void ClickTablefeature() {

		try {
			scrollUntilVisible(DriverManager.getMobileDriver(), tablesFeature, 10);
			// scrollToElementByText(TablesFeatureText, DriverManager.getMobileDriver());
			BaseTest.getLogger(DashboardPage.class).info("scroll to product feature");
			clickCustom(tablesFeature, "Tables", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(DashboardPage.class).info(CLASS_NAME + "-" + "Tables feature clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click Table feature  ", e);
			throw e;
		}

	}

	public void ClickvariantMasterfeature() {

		try {
			scrollUntilVisible(DriverManager.getMobileDriver(), variantMasterFeature, 10);
			// scrollToElementByText(variantMasterFeatureText,
			// DriverManager.getMobileDriver());
			BaseTest.getLogger(DashboardPage.class).info("scroll to product feature");
			clickCustom(variantMasterFeature, "Tables", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(DashboardPage.class)
					.info(CLASS_NAME + "-" + "variantMaster feature clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click variantMaster feature  ", e);
			throw e;
		}

	}

	public void ClickPriceCataloguefeature() {

		try {
			scrollUntilVisible(DriverManager.getMobileDriver(), priceCatalogFeature, 10);
			// scrollToElementByText(PriceCatalogFeatureText,
			// DriverManager.getMobileDriver());
			BaseTest.getLogger(DashboardPage.class).info("scroll to product feature");
			clickCustom(priceCatalogFeature, "Tables", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(DashboardPage.class)
					.info(CLASS_NAME + "-" + "PriceCatalog feature clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click PriceCatalog feature  ", e);
			throw e;
		}

	}

	public void ClickInventorySetup() {

		try {
			scrollUntilVisible(DriverManager.getMobileDriver(), inventorySetup, 10);
			// scrollByText(inventorysetupText, DriverManager.getMobileDriver(),
			// BaseTest.platform);
			BaseTest.getLogger(DashboardPage.class).info("scroll to product category  feature");
			clickCustom(inventorySetup, "product category", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(DashboardPage.class)
					.info(CLASS_NAME + "-" + "productCategory Feature clicked successfully clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click product category feature  ", e);
			throw e;
		}

	}

	public void clickOnProductCategoriesFeature() {

		try {
			scrollUntilVisible(DriverManager.getMobileDriver(), productCategoryFeature, 10);
			// scrollByText(productcategoryFeatureText,
			// DriverManager.getMobileDriver(),BaseTest.platformType);
			BaseTest.getLogger(DashboardPage.class).info("scroll to product category  feature");
			clickCustom(productCategoryFeature, "product category", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(DashboardPage.class)
					.info(CLASS_NAME + "-" + "productCategory Feature clicked successfully clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click product category feature  ", e);
			throw e;
		}

	}

	public void clickOnProductBrandsFeature(String Platform) {
		if (Platform.equalsIgnoreCase("android")) {
			try {
				scrollUntilVisible(DriverManager.getMobileDriver(), productBrandFeature, 10);
				// scrollByText(productBrandFeatureText, DriverManager.getMobileDriver(),
				// BaseTest.platformType);
				// scrollToElementByText(productBrandFeatureText,
				// DriverManager.getMobileDriver());
				BaseTest.getLogger(DashboardPage.class).info("scroll to productBrand feature");
				clickCustom(productBrandFeature, "product brands", TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(DashboardPage.class)
						.info(CLASS_NAME + "-" + "productBrandFeature clicked successfully clicked successfully");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click product Brand feature  ", e);
				throw e;
			}
		}

		else {

		}

	}

	public void clickOnDepartmentFeature(String platform) {

		if (platform.equalsIgnoreCase("android")) {

			try {
				scrollUntilVisible(DriverManager.getMobileDriver(), departmentsFeature, 10);
				// scrollByText(DepartmentsFeatureText, DriverManager.getMobileDriver(),
				// BaseTest.platformType);
				BaseTest.getLogger(DashboardPage.class).info("scroll to DepartmentsFeature");
				clickCustom(departmentsFeature, "departments", TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(DashboardPage.class)
						.info(CLASS_NAME + "-" + "DepartmentsFeature clicked successfully clicked successfully");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click product department feature  ", e);
				throw e;
			}
		} else {

		}

	}

	public void clickOnCustomerFeature() {

		try {
			scrollUntilVisible(DriverManager.getMobileDriver(), customersFeature, 10);
			// scrollByText(CustomerFeatureText, DriverManager.getMobileDriver(),
			// BaseTest.platformType);
			// scrollToElementByText(CustomerFeatureText, DriverManager.getMobileDriver());
			BaseTest.getLogger(DashboardPage.class).info("scroll to DepartmentsFeature");
			clickCustom(customersFeature, "departments", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(DashboardPage.class)
					.info(CLASS_NAME + "-" + "DepartmentsFeature clicked successfully clicked successfully");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click  customer feature  ", e);
			throw e;
		}

	}

	public void clickOnSupplierFeature() {

		try {
			scrollUntilVisible(DriverManager.getMobileDriver(), suppliersFeature, 10);
			// scrollByText(SuppliersFeatureText, DriverManager.getMobileDriver(),
			// BaseTest.platformType);
			BaseTest.getLogger(DashboardPage.class).info("scroll to SupplierFeature");
			clickCustom(suppliersFeature, "SupplierFeature", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(DashboardPage.class)
					.info(CLASS_NAME + "-" + "SupplierFeature clicked successfully clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click  supplier feature  ", e);
			throw e;
		}

	}

	public void clickOnInvoiceFeature() {
		try {
			// scrollToElementByText(CustomerFeatureText, DriverManager.getMobileDriver());
			// BaseTest.getLogger(DashboardPage.class).info("scroll to DepartmentsFeature");
			clickCustom(menuInvoiceFeature, "menuInvoiceFeature", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(DashboardPage.class)
					.info(CLASS_NAME + "-" + "menuInvoiceFeature clicked successfully clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click  Invoice feature  ", e);
			throw e;
		}

	}

	public void clickOnExpenseFeature() {
		try {

			// scrollByText(expenseFeatureText,
			// DriverManager.getMobileDriver(),BaseTest.platform);
			scrollUntilVisible(DriverManager.getMobileDriver(), expenseFeature, 10);

			BaseTest.getLogger(DashboardPage.class).info("scroll to ExpenseFeatureText");
			clickCustom(expenseFeature, "ExpenseFeatureText", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(DashboardPage.class)
					.info(CLASS_NAME + "-" + "ExpenseFeatureText clicked successfully clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click  Expense feature  ", e);
			throw e;
		}

	}

	public void clickOnKitchenOrderFeature() {
		try {
			// scrollToElementByText(KitchenOrderFeatureText,
			// DriverManager.getMobileDriver());
			BaseTest.getLogger(DashboardPage.class).info("scroll to KitchenOrderFeatureText");
			clickCustom(kitchenOrderFeature, "KitchenOrderFeatureText", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(DashboardPage.class)
					.info(CLASS_NAME + "-" + "KitchenOrderFeatureText clicked successfully clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click  KitchenOrder feature  ", e);
			throw e;
		}

	}

	public void ClickOrderFeature() {
		try {
			// scrollToElementByText(producttextinmenu, DriverManager.getMobileDriver());
			// BaseTest.getLogger(DashboardPage.class).info("scroll to product feature");
			clickCustom(menuOrdersFeature, "Order", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(DashboardPage.class).info(CLASS_NAME + "-" + "Order feature clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click  Order feature  ", e);
			throw e;
		}
	}

	// Created by Vivek on 9/12/25
	public void ClickPurchasefeature() {

		try {

			scrollByText(purchaseFeatureText, DriverManager.getMobileDriver(), BaseTest.platformType);
			BaseTest.getLogger(DashboardPage.class).info("scroll to PurchaseFeature");
			clickCustom(menuPurchaseFeature, "purchase", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(DashboardPage.class).info(CLASS_NAME + "-" + "purchase feature clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click  purchase feature  ", e);
			throw e;
		}

	}

	public void ClickEstimationsfeature() {
		try {
			// scrollByText(Estimationtext,
			// DriverManager.getMobileDriver(),BaseTest.platform);
			clickCustom(menuEstimationsFeature, "Estimations", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(DashboardPage.class).info(CLASS_NAME + "-" + "Estimations feature clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click  Estimation feature  ", e);
			throw e;
		}

	}

	public void ClickOnTransactionModule() {
		try {
			scrollByText(transactionText, DriverManager.getMobileDriver(), BaseTest.platform);
			clickCustom(transactionModule, "Estimations", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(DashboardPage.class).info(CLASS_NAME + "-" + "Estimations feature clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click  Estimation feature  ", e);
			throw e;
		}

	}

	public void ClickUnitFeature() {
		try {
			scrollUntilVisible(DriverManager.getMobileDriver(), unitsFeature, 10);
			// scrollByText(UnitsFeatureText, DriverManager.getMobileDriver(),BaseTest.);
			// scrollToElementByText("Units",DriverManager.getMobileDriver());
			BaseTest.getLogger(DashboardPage.class).info("scroll to unit feature");
			clickCustom(unitsFeature, "unit", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(DashboardPage.class).info(CLASS_NAME + "-" + "unit feature clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click unit feature", e);
			throw e;
		}
	}

	public void ClickSalesReturnsfeature() {
		try {
			// scrollToElementByText(producttextinmenu, DriverManager.getMobileDriver());
			// BaseTest.getLogger(DashboardPage.class).info("scroll to product feature");
			clickCustom(menuSalesReturnsFeature, "SalesReturns", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(DashboardPage.class)
					.info(CLASS_NAME + "-" + "SalesReturns feature clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click  SalesRetrun feature  ", e);
			throw e;
		}

	}

	public void ClickOnInventoryFeature() {

		try {
			scrollByText(inventoryFeatureText, DriverManager.getMobileDriver(), BaseTest.platformType);
			clickCustom(inventoryFeature, "inventory", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(DashboardPage.class).info(CLASS_NAME + "-" + "inventory feature clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click  Inventory feature  ", e);
			throw e;
		}

	}

	public void ClickWalletAmountByCustomerfeature() {

		try {
			scrollToElementByText(walletAmntByCustomerFeatureText, DriverManager.getMobileDriver());
			BaseTest.getLogger(DashboardPage.class).info("scroll to wallet Amount By customer feature");
			clickCustom(walletAmountByCustomer, "walletAmountBycusstomer", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(DashboardPage.class)
					.info(CLASS_NAME + "-" + "walletAmountBycusstomer feature clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click  wallet Amount By cistomer feature  ",
					e);
			throw e;
		}

	}

	public void signoutJbApp() {
		try {
			// scrollByText(logOutText, DriverManager.getWebDriver(), BaseTest.platform);
			clickCustom(logoutBtn, "logoutBtn", TIMEOUT, DriverManager.getMobileDriver());
			// yesText.click();
			clickCustom(popupYesBtn, "popupYesBtn", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(DashboardPage.class).info(CLASS_NAME + "-" + "logoutBtn clicked successfully");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click  wallet Amount By cistomer feature  ",
					e);
			throw e;
		}

	}

	public void signoutJbIOSApp() {
		try {
			WebElement signout = DriverManager.getMobileDriver()
					.findElement(By.xpath("//XCUIElementTypeStaticText[@name='Logout']/.."));

			waitForElementVisibility(signout, TIMEOUT, DriverManager.getMobileDriver());
			clickCustom(signout, "signout", TIMEOUT, DriverManager.getMobileDriver());

			// If confirmation pops up
			// WebElement yesButton = DriverManager.getMobileDriver()
			// .findElement(By.xpath("//XCUIElementTypeStaticText[@name='Yes']/.."));
			// clickCustom(yesButton, "Yes Button", timeout,
			// DriverManager.getMobileDriver());

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click Logout", e);
			throw e;
		}
	}

	public void clickOnProductionFeature() {
		try {
			// scrollToElementByText(ProductionText, DriverManager.getMobileDriver());
			// BaseTest.getLogger(DashboardPage.class).info("scroll to product category
			// feature");
			clickCustom(productionFeature, "Production Feature", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(DashboardPage.class)
					.info(CLASS_NAME + "-" + "Production Feature clicked successfully clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click Production Feature", e);
			throw e;
		}
	}

	public void ClickOnCancelOrderAnalysisReport() {
		try {
			scrollUntilVisible(DriverManager.getMobileDriver(), cancelOrderAnalysisReport, 10);
			// scrollToElementByText(CancelOrderAnalysisReportFeatureText,
			// DriverManager.getMobileDriver());
			BaseTest.getLogger(DashboardPage.class).info("scroll to Cancel Order Analysis Report");
			clickCustom(cancelOrderAnalysisReport, "Cancel Order Analysis Report", TIMEOUT,
					DriverManager.getMobileDriver());
			BaseTest.getLogger(DashboardPage.class).info("CancelOrderAnalysisReport clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error("Failed to click CancelOrderAnalysisReport feature", e);
			throw e;
		}
	}

	public void clickOnUserManagement() {
		try {
			scrollUntilVisible(DriverManager.getMobileDriver(), userManagement, 10);
			// scrollByText(UserManagementFeatureText, DriverManager.getMobileDriver(),
			// BaseTest.platform);
			// scrollToElementByText(UserManagementFeatureText,
			// DriverManager.getMobileDriver());
			BaseTest.getLogger(DashboardPage.class).info("scroll to UserManagement");
			clickCustom(userManagement, "UserManagement", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(DashboardPage.class)
					.info(CLASS_NAME + "-" + "UserManagement clicked successfully clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click UserManagement", e);
			throw e;
		}
	}

	public void swipe(String direction, AppiumDriver driver) {
		try {
			JavascriptExecutor js = (JavascriptExecutor) driver;
			Map<String, Object> params = new HashMap<>();
			params.put("direction", direction.toLowerCase()); // "up", "down", "left", "right"
			js.executeScript("mobile: swipe", params);
			System.out.println("Swiped " + direction + " successfully");
		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("Swipe " + direction + " failed: " + e.getMessage());
		}
	}

	// Created By debasish on 26/12/2025
	public static void forceStopApp(String udid, String appPackage) {
		try {
			String command = "adb -s " + udid + " shell am force-stop " + appPackage;
			Runtime.getRuntime().exec(command).waitFor();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	// Created By debasish on 26/12/2025
	public static void startAppUsingAdb(String udid, String appPackage, String appActivity) {
		try {
			Runtime.getRuntime().exec("adb -s " + udid + " shell am start -n " + appPackage + "/" + appActivity);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void swipeUp(AppiumDriver driver) {

		Dimension size = driver.manage().window().getSize();

		int startX = size.width / 2;

		// Short swipe distance
		int startY = (int) (size.height * 0.65);
		int endY = (int) (size.height * 0.45);

		PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
		Sequence swipe = new Sequence(finger, 1);

		swipe.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, startY));

		swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));

		// Slower movement to avoid fling
		swipe.addAction(finger.createPointerMove(Duration.ofMillis(600), PointerInput.Origin.viewport(), startX, endY));

		swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

		driver.perform(Collections.singletonList(swipe));
	}

	public WebElement scrollUntilVisible(AppiumDriver driver, WebElement element, int maxSwipes) {

		for (int i = 0; i < maxSwipes; i++) {
			try {

				if (element.isDisplayed()) {
					return element;
				}
			} catch (NoSuchElementException e) {
				swipeUp(driver);
			}
		}
		throw new NoSuchElementException("Element not found after " + maxSwipes + " swipes: " + element);
	}

//Created By debasish on 29/12/2025
	public static boolean isAppRunning(String udid, String appPackage) {
		try {
			Process process = Runtime.getRuntime().exec("adb -s " + udid + " shell pidof " + appPackage);
			BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
			String pid = reader.readLine();
			return pid != null && !pid.isEmpty();
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

//Created By debasish on 26/12/2025
	public static void relaunchApp(String udid, String appPackage, String appActivity) {
		try {
			// Stop app if running
			Runtime.getRuntime().exec("adb -s " + udid + " shell am force-stop " + appPackage).waitFor();

			// Start app
			Runtime.getRuntime().exec("adb -s " + udid + " shell am start -n " + appPackage + "/" + appActivity);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

//Created By Pri on 8/1/2026

	public void ClickOnAppSettingsModule() {
		try {
			clickCustom(appSettings, "AppSettings", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(DashboardPage.class).info(CLASS_NAME + "-" + "AppSettings  clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click  AppSettings ", e);
			throw e;
		}

	}

//Created By Debasish on 8/1/2026
	public static boolean isDriverAlive() {
		try {
			DriverManager.getMobileDriver().getSessionId();
			return true;
		} catch (Exception e) {
			return false;
		}
	}

//Created By Debasish on 20/02/2026
	public void scrollToDashboardTabLayoutOption(String dashboardTabLayoutOptionText) {

		String uiScrollables = "new UiScrollable(new UiSelector()"
				+ ".className(\"androidx.recyclerview.widget.RecyclerView\"))" + ".setAsHorizontalList()"
				+ ".scrollIntoView(new UiSelector().textContains(\"" + dashboardTabLayoutOptionText + "\"));";

		DriverManager.getMobileDriver().findElement(AppiumBy.androidUIAutomator(uiScrollables));
	}

	//Created By Debasish on 20/02/2026
	public void selectDashboardTabLayout(String tabOption) {
		try {

			scrollToElementByText(tabOption, DriverManager.getMobileDriver());
			By productLocator = By.xpath("//android.widget.TextView[@text='" + tabOption + "']");
			waitForElementVisibility(DriverManager.getMobileDriver().findElement(productLocator), TIMEOUT,
					DriverManager.getMobileDriver());
			WebElement ele = DriverManager.getMobileDriver().findElement(productLocator);
			clickCustom(ele, "product", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(InvoiceBillingPage.class)
					.info(CLASS_NAME + "-" + "product added into cart successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to add product '" + tabOption + "' to cart", e);
			throw e;

		}
	}
	
	
	//Created by Debasish on 26/02/2026
	public void clickTaxRatesFeature() {
		try {
			// scrollByText(AgentsFeatureText,
			// DriverManager.getMobileDriver(),BaseTest.platform);
			scrollUntilVisible(DriverManager.getMobileDriver(), taxRatesFeature, 10);
			BaseTest.getLogger(DashboardPage.class).info("scroll to agnets feature");
			clickCustom(taxRatesFeature, "taxRates", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(DashboardPage.class).info("taxRatesFeature clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click taxRatesFeature", e);
			throw e;
		}
	}
	
	
	
	//BinLocation feature
		@AndroidFindBy(xpath = "//android.widget.TextView[@text='Bin Locations']")private WebElement BinLocationsFeature;
		String BinLocationsFeatureText="BinLocations";
	public void ClickOnBinLocationFeature() {
	       try {
	    	   scrollUntilVisible(DriverManager.getMobileDriver(), BinLocationsFeature, 10);
	         //  scrollByText(UnitsFeatureText, DriverManager.getMobileDriver(),BaseTest.);
	       	//scrollToElementByText("Units",DriverManager.getMobileDriver());
	           BaseTest.getLogger(DashboardPage.class).info("scroll to BinLocations feature");
	           clickCustom(BinLocationsFeature, "BinLocations", TIMEOUT, DriverManager.getMobileDriver());
	           BaseTest.getLogger(DashboardPage.class).info(CLASS_NAME + "-" + "Binlocations feature clicked successfully");
	       } catch (Exception e) {
	           BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click Binlocations feature", e);
	           throw e;
	       }
	   }
	 

}
