package webPages.Master.Department;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import commonClass.GenericMethods;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class BODepartmentListPage extends WebDriverUtility {

	@FindBy(xpath = "//img[@id='body_parentCallbackPanel_ParentGrid_btnAddImg']")
	private WebElement addButton;
	@FindBy(xpath = "//img[@id='body_parentCallbackPanel_ParentGrid_txt_CustomSearch_B1Img']")
	private WebElement searchIcon;
	@FindBy(xpath = "//div[@id='body_parentCallbackPanel_ParentGrid_appGrid_cell0_6_Department_0']")
	private WebElement searchedDept;
	@FindBy(xpath = "//input[@id='body_parentCallbackPanel_ParentGrid_txt_CustomSearch_I']")
	private WebElement searchBar;
	@FindBy(xpath = "//div[@id='body_parentCallbackPanel_ParentGrid_refreshCallback_btnRefresh_CD']")
	private WebElement refreshIcon;
	@FindBy(id = "body_parentCallbackPanel_ParentGrid_appGrid_DXCBtn0")
	private WebElement editIcon;
	@FindBy(xpath = "//a[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXCBtn1']")
	private WebElement deleteIcon;
	@FindBy(xpath = "//div[@id='body_parentCallbackPanel_ParentGrid_menuSettings_DXI0_T']")
	private WebElement settingIcon;
	@FindBy(xpath = "//div[@id='body_parentCallbackPanel_ParentGrid_menuExport_DXI0_T']")
	private WebElement exportIcon;
	@FindBy(xpath = "//div[@id='body_parentCallbackPanel_ParentGrid_menuUtilities_DXI0_T']")
	private WebElement gridIcon;
	@FindBy(xpath = "//div[@id='body_parentCallbackPanel_ChildCallbackPanel_PageControlChild_ChildGrid1_btnAdd_CD']")
	private WebElement docAddButton;
	@FindBy(xpath = "//input[@id='body_parentCallbackPanel_ChildCallbackPanel_PageControlChild_ChildGrid1_txt_CustomSearch_I']")
	private WebElement docSearchBar;
	@FindBy(xpath = "//div[@id='body_parentCallbackPanel_ChildCallbackPanel_PageControlChild_ChildGrid1_appGrid_cell0_9_Document_0']']")
	private WebElement searchedDocDept;
	@FindBy(xpath = "//td[@id='body_parentCallbackPanel_ChildCallbackPanel_PageControlChild_ChildGrid1_txt_CustomSearch_B1']")
	private WebElement docSearchIcon;
	@FindBy(xpath = "//div[@id='body_parentCallbackPanel_ChildCallbackPanel_PageControlChild_ChildGrid1_refreshCallback_btnRefresh_CD']")
	private WebElement docRefreshIcon;
	@FindBy(xpath = "//div[@id='body_parentCallbackPanel_ChildCallbackPanel_PageControlChild_ChildGrid1_menuSettings_DXI0_T']")
	private WebElement docSettingIcon;
	@FindBy(xpath = "//div[@id='body_parentCallbackPanel_ChildCallbackPanel_PageControlChild_ChildGrid1_menuExport_DXI0_T']")
	private WebElement docExportIcon;
	@FindBy(xpath = "//a[@id='body_parentCallbackPanel_ChildCallbackPanel_PageControlChild_ChildGrid1_appGrid_DXCBtn0']")
	private WebElement docEditIcon;
	@FindBy(xpath = "//a[@id='body_parentCallbackPanel_ChildCallbackPanel_PageControlChild_ChildGrid1_appGrid_DXCBtn1']")
	private WebElement docDeleteIcon;
	@FindBy(xpath = "//a[@id='body_parentCallbackPanel_ChildCallbackPanel_PageControlChild_T1T']//span[@class='dx-vam'][normalize-space()='Notes']")
	private WebElement notesButton;
	@FindBy(xpath = "//div[@id='body_parentCallbackPanel_ChildCallbackPanel_PageControlChild_dataviewNotes_btnAddNotes']")
	private WebElement notesAddButton;
	@FindBy(xpath = "//div[@id='body_parentCallbackPanel_ChildCallbackPanel_PageControlChild_dataviewNotes_btnRefresh_CD']")
	private WebElement notesRefreshButton;
	@FindBy(xpath = "//div[@id='body_parentCallbackPanel_ChildCallbackPanel_PageControlChild_dataviewNotes_menuExport_DXI0_T']")
	private WebElement notesExportIcon;
	@FindBy(xpath = "//div[@id='body_parentCallbackPanel_ParentGrid_menuExport_DXI0i0_T']//span[@title='PDF'][normalize-space()='PDF']")
	private WebElement pdfClick;
	@FindBy(id = "body_parentCallbackPanel_ChildCallbackPanel_PageControlChild_ChildGrid1_btnConfirm")
	private WebElement btnDelete_Confirm_Yes;

	public BODepartmentListPage()

	{
		PageFactory.initElements(DriverManager.getWebDriver(), this);
	}

	String TIMEOUT = new PropertyFileUtility().getPropertyFileData("timeout", IpathConstant.propertyFIlepath);
	String CLASS_NAME = Thread.currentThread().getStackTrace()[1].getClassName();

	// Created By Mohan on 24/03/2026
	public void clickOnAddButton() {
		try {
			waitForElementVisibility(addButton, TIMEOUT, DriverManager.getWebDriver());

			clickCustom(addButton, "This is Add Button", TIMEOUT, DriverManager.getWebDriver());
			BaseTest.getLogger(BODepartmentListPage.class).info(CLASS_NAME + "" + "Add Button clicked Successfully");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "Unable to click on Add Button");
			throw e;
		}

	}

	// Created By Mohan on 24/03/2026
	public void enterDataInSearchBar(String searchedData) {
		try {
			threadSleep(
					new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
			threadSleep(
					new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
			clearCustom(searchBar, "Entered Data in Search", TIMEOUT, DriverManager.getWebDriver());
			sendKeys(searchBar, "Serach Bar", searchedData, TIMEOUT, DriverManager.getWebDriver());
			BaseTest.getLogger(BODepartmentListPage.class).info(CLASS_NAME + "" + "Enter Data Successfully");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "Unable to Enter Data");
			throw e;
		}
	}

	// Created By Mohan on 26/03/2026
	public void validateCreatedDepartment(String expectedDepartment) {

		try {
			threadSleep(
					new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
			threadSleep(
					new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
			GenericMethods.fn_WebElement_Highlight("Web", searchedDept);

			String actual = getElementText(searchedDept, DriverManager.getWebDriver(), TIMEOUT);
			Assert.assertEquals(actual, expectedDepartment);

			BaseTest.getLogger(BODepartmentListPage.class).info(CLASS_NAME + "-" + "successfully verified Department");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to verify Department ", e);
			throw e;
		}
	}

// Created By Mohan on 24/03/2026
	public void clickOnSearchIcon() {
		try {
			waitForElementVisibility(searchIcon, TIMEOUT, DriverManager.getWebDriver());

			clickCustom(searchIcon, "This is Search Icon", TIMEOUT, DriverManager.getWebDriver());
			BaseTest.getLogger(BODepartmentListPage.class).info(CLASS_NAME + "" + "Search Icon clicked Successfully");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "Unable to click on Search Icon");
			throw e;
		}

	}

// Created By Mohan on 26/03/2026
	public void clickOnRefreshIcon() {
		try {
			waitForElementVisibility(refreshIcon, TIMEOUT, DriverManager.getWebDriver());

			clickCustom(refreshIcon, "This is Refresh Icon", TIMEOUT, DriverManager.getWebDriver());
			BaseTest.getLogger(BODepartmentListPage.class).info(CLASS_NAME + "" + "Refresh Icon clicked Successfully");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "Unable to click on Refresh Icon");
			throw e;
		}

	}

//Created By Mohan on 26/03/2026
	public void clickOnEditIcon() {
		try {
			threadSleep(
					new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
			threadSleep(
					new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
			waitForElementVisibility(editIcon, TIMEOUT, DriverManager.getWebDriver());

			clickCustom(editIcon, "This is Edit Icon", TIMEOUT, DriverManager.getWebDriver());
			BaseTest.getLogger(BODepartmentListPage.class).info(CLASS_NAME + "" + "Edit Icon clicked Successfully");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "Unable to click on Edit Icon");
			throw e;
		}

	}

//Created By Mohan on 26/03/2026
	public void clickOnDeleteIcon() {
		try {

			waitForElementVisibility(deleteIcon, TIMEOUT, DriverManager.getWebDriver());
			threadSleep(
					new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));

			clickCustom(deleteIcon, "This is Delete Icon", TIMEOUT, DriverManager.getWebDriver());
			BaseTest.getLogger(BODepartmentListPage.class).info(CLASS_NAME + "" + "Delete Icon clicked Successfully");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "Unable to click on Delete Icon");
			throw e;
		}

	}

//Created By Mohan on 26/03/2026
	public void clickOnYesBtnForDeleteDepartment() {
		try {
			threadSleep(
					new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
			clickCustom(btnDelete_Confirm_Yes, " Yes Button for delete record", TIMEOUT, DriverManager.getWebDriver());
			BaseTest.getLogger(BODepartmentListPage.class)
					.info(CLASS_NAME + "-" + "  Yes Button for delete record clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click   Yes Button for delete record", e);
			throw e;
		}
	}

//Created By Mohan on 26/03/2026
	public void departmentValidationAfterDelete(String department, boolean shouldExist) {
		try {
			threadSleep(new PropertyFileUtility().getPropertyFileData("payment", IpathConstant.propertyFIlepath));
			By DepartmentLocator = By.xpath("//span[@text='" + department + "']");

			List<WebElement> elements = DriverManager.getWebDriver().findElements(DepartmentLocator);

			if (shouldExist) {
				// Validation for created Department (it should exist)
				if (!elements.isEmpty() && elements.get(0).isDisplayed()) {
					String actualText = getElementText(elements.get(0), DriverManager.getWebDriver(), TIMEOUT);
					Assert.assertEquals(actualText, department, "Department name mismatch after creation!");
					BaseTest.getLogger(BODepartmentListPage.class)
							.info(CLASS_NAME + " - Department '" + department + "' is displayed as expected.");
				} else {
					Assert.fail("Department '" + department + "' not found after creation!");
				}
			} else {
				// Validation for deleted category (it should not exist)
				if (elements.isEmpty()) {
					BaseTest.getLogger(BODepartmentListPage.class).info(
							CLASS_NAME + " - Department '" + department + "' is successfully deleted and not visible.");
				} else {
					Assert.fail("Department '" + department + "' is still visible after deletion!");
				}
			}

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + " - Validation failed for Department: " + department, e);
			throw e;
		}

	}

//Created By Mohan on 26/03/2026
	public void clickOnSettingIcon() {
		try {
			waitForElementVisibility(settingIcon, TIMEOUT, DriverManager.getWebDriver());

			clickCustom(settingIcon, "This is setting Icon", TIMEOUT, DriverManager.getWebDriver());
			BaseTest.getLogger(BODepartmentListPage.class).info(CLASS_NAME + "" + "setting Icon clicked Successfully");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "Unable to click on setting Icon");
			throw e;
		}

	}

	public void clickOnExportIcon() {
		try {
			waitForElementVisibility(exportIcon, TIMEOUT, DriverManager.getWebDriver());

			clickCustom(exportIcon, "This is Export Icon", TIMEOUT, DriverManager.getWebDriver());
			BaseTest.getLogger(BODepartmentListPage.class).info(CLASS_NAME + "" + "Export Icon clicked Successfully");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "Unable to click on Export Icon");
			throw e;
		}

	}

//Created By Mohan on 26/03/2026
	public void clickOnGridIcon() {
		try {
			waitForElementVisibility(gridIcon, TIMEOUT, DriverManager.getWebDriver());

			clickCustom(gridIcon, "This is Grid Icon", TIMEOUT, DriverManager.getWebDriver());
			BaseTest.getLogger(BODepartmentListPage.class).info(CLASS_NAME + "" + "Grid Icon clicked Successfully");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "Unable to click on Grid Icon");
			throw e;
		}

	}

//Created By Mohan on 26/03/2026
	public void clickOnDocAddButton() {
		try {
			waitForElementVisibility(docAddButton, TIMEOUT, DriverManager.getWebDriver());

			clickCustom(docAddButton, "This is Document Add Button", TIMEOUT, DriverManager.getWebDriver());
			BaseTest.getLogger(BODepartmentListPage.class)
					.info(CLASS_NAME + "" + "Document Add Button clicked Successfully");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "Unable to click on Document Add Button");
			throw e;
		}

	}

//Created By Mohan on 26/03/2026
	public void enterDataInDocSearchBar(String docSearchedData) {
		try {
			clearCustom(docSearchBar, "Entered Data in Search", TIMEOUT, DriverManager.getWebDriver());
			sendKeys(docSearchBar, "DocSearchbar ", docSearchedData, TIMEOUT, DriverManager.getWebDriver());
			BaseTest.getLogger(BODepartmentListPage.class).info(CLASS_NAME + "" + "Enter Data Successfully");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "Unable to Enter Data");
			throw e;
		}
	}

//Created By Mohan on 26/03/2026
	public void validateCreatedDocument(String expectedDocumentDepartment) {

		try {
			threadSleep(
					new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
			threadSleep(
					new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
			GenericMethods.fn_WebElement_Highlight("Web", searchedDocDept);

			String actual = getElementText(searchedDocDept, DriverManager.getWebDriver(), TIMEOUT);
			Assert.assertEquals(actual, expectedDocumentDepartment);

			BaseTest.getLogger(BODepartmentListPage.class)
					.info(CLASS_NAME + "-" + "successfully verified document Department");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to verify document department ", e);
			throw e;
		}
	}

//Created By Mohan on 26/03/2026
	public void clickOnDocSearchIcon() {
		try {
			waitForElementVisibility(docSearchIcon, TIMEOUT, DriverManager.getWebDriver());

			clickCustom(docSearchIcon, "This is Document Search Icon", TIMEOUT, DriverManager.getWebDriver());
			BaseTest.getLogger(BODepartmentListPage.class)
					.info(CLASS_NAME + "" + "Document Search Icon clicked Successfully");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "Unable to click on Document Search Icon");
			throw e;
		}

	}

//Created By Mohan on 26/03/2026
	public void clickOnDocRefreshIcon() {
		try {
			waitForElementVisibility(docRefreshIcon, TIMEOUT, DriverManager.getWebDriver());

			clickCustom(docRefreshIcon, "This is DocRefreshIcon", TIMEOUT, DriverManager.getWebDriver());
			BaseTest.getLogger(BODepartmentListPage.class)
					.info(CLASS_NAME + "" + "Document RefreshIcon clicked Successfully");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "Unable to click on Document Refresh Icon");
			throw e;
		}

	}

//Created By Mohan on 26/03/2026
	public void clickOnDocSettingIcon() {
		try {
			waitForElementVisibility(docSettingIcon, TIMEOUT, DriverManager.getWebDriver());

			clickCustom(docSettingIcon, "This is Document setting Icon", TIMEOUT, DriverManager.getWebDriver());
			BaseTest.getLogger(BODepartmentListPage.class)
					.info(CLASS_NAME + "" + " Document Setting Icon clicked Successfully");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "Unable to click on  Document  setting Icon");
			throw e;
		}

	}

//Created By Mohan on 26/03/2026
	public void clickOnDocExportIcon() {
		try {
			waitForElementVisibility(docExportIcon, TIMEOUT, DriverManager.getWebDriver());

			clickCustom(docExportIcon, "This is Document Export Icon", TIMEOUT, DriverManager.getWebDriver());
			BaseTest.getLogger(BODepartmentListPage.class)
					.info(CLASS_NAME + "" + "Document Export Icon clicked Successfully");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "Unable to click on Document Export Icon");
			throw e;
		}

	}

//Created By Mohan on 26/03/2026
	public void clickOnDocEditIcon() {
		try {
			waitForElementVisibility(docEditIcon, TIMEOUT, DriverManager.getWebDriver());

			clickCustom(docEditIcon, "This is Edit Icon", TIMEOUT, DriverManager.getWebDriver());
			BaseTest.getLogger(BODepartmentListPage.class)
					.info(CLASS_NAME + "" + "Document Edit Icon clicked Successfully");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "Unable to click on Document Edit Icon");
			throw e;
		}

	}

//Created By Mohan on 26/03/2026
	public void clickOnDocDeleteIcon() {
		try {
			waitForElementVisibility(docDeleteIcon, TIMEOUT, DriverManager.getWebDriver());

			clickCustom(docDeleteIcon, "This is Document Delete Icon", TIMEOUT, DriverManager.getWebDriver());
			BaseTest.getLogger(BODepartmentListPage.class)
					.info(CLASS_NAME + "" + "Delete Document Icon clicked Successfully");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "Unable to click on Document Delete Icon");
			throw e;
		}

	}

//Created By Mohan on 26/03/2026
	public void clickOnNotesButton() {
		try {
			waitForElementVisibility(notesButton, TIMEOUT, DriverManager.getWebDriver());

			clickCustom(notesButton, "This is Notes Button", TIMEOUT, DriverManager.getWebDriver());
			BaseTest.getLogger(BODepartmentListPage.class).info(CLASS_NAME + "" + "Notes Button clicked Successfully");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "Unable to click on Notes Button");
			throw e;
		}

	}

	public void clickOnNotesAddButton() {
		try {
			waitForElementVisibility(notesAddButton, TIMEOUT, DriverManager.getWebDriver());

			clickCustom(notesAddButton, "This is Notes Add Button", TIMEOUT, DriverManager.getWebDriver());
			BaseTest.getLogger(BODepartmentListPage.class)
					.info(CLASS_NAME + "" + "Notes Add Button clicked Successfully");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "Unable to click on Notes Add Button");
			throw e;
		}

	}

//Created By Mohan on 26/03/2026
	public void clickOnNotesRefreshIcon() {
		try {
			waitForElementVisibility(notesRefreshButton, TIMEOUT, DriverManager.getWebDriver());

			clickCustom(notesRefreshButton, "This is NotesRefreshIcon", TIMEOUT, DriverManager.getWebDriver());
			BaseTest.getLogger(BODepartmentListPage.class)
					.info(CLASS_NAME + "" + "Notes RefreshIcon clicked Successfully");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "Unable to click on Notes Refresh Icon");
			throw e;
		}

	}

//Created By Mohan on 26/03/2026
	public void clickOnNotesExportIcon() {
		try {
			waitForElementVisibility(notesExportIcon, TIMEOUT, DriverManager.getWebDriver());

			clickCustom(notesExportIcon, "This is Notes Export Icon", TIMEOUT, DriverManager.getWebDriver());
			BaseTest.getLogger(BODepartmentListPage.class)
					.info(CLASS_NAME + "" + "Notes Export Icon clicked Successfully");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "Unable to click on Notes Export Icon");
			throw e;
		}

	}

//Created By Mohan on 26/03/2026
	public void checkDepartmentListElementDisplay() {
		try {
			waitForElementVisibility(addButton, TIMEOUT, DriverManager.getWebDriver());

			BaseTest.getLogger(BODepartmentListPage.class).info(CLASS_NAME + "" + "Add Button clicked Successfully");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "Unable to click on Add Button");
			throw e;
		}

		try {
			waitForElementVisibility(searchBar, TIMEOUT, DriverManager.getWebDriver());

			BaseTest.getLogger(BODepartmentListPage.class).info(CLASS_NAME + "" + "Enter Data Successfully");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "Unable to Enter Data");
			throw e;
		}

		try {
			waitForElementVisibility(searchIcon, TIMEOUT, DriverManager.getWebDriver());

			BaseTest.getLogger(BODepartmentListPage.class).info(CLASS_NAME + "" + "Enter Data Successfully");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "Unable to Enter Data");
			throw e;
		}

		try {
			waitForElementVisibility(refreshIcon, TIMEOUT, DriverManager.getWebDriver());

			BaseTest.getLogger(BODepartmentListPage.class).info(CLASS_NAME + "" + "Enter Data Successfully");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "Unable to Enter Data");
			throw e;
		}

		try {
			waitForElementVisibility(editIcon, TIMEOUT, DriverManager.getWebDriver());

			BaseTest.getLogger(BODepartmentListPage.class).info(CLASS_NAME + "" + "Enter Data Successfully");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "Unable to Enter Data");
			throw e;
		}

		try {
			waitForElementVisibility(deleteIcon, TIMEOUT, DriverManager.getWebDriver());

			BaseTest.getLogger(BODepartmentListPage.class).info(CLASS_NAME + "" + "Enter Data Successfully");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "Unable to Enter Data");
			throw e;
		}
		try {
			waitForElementVisibility(settingIcon, TIMEOUT, DriverManager.getWebDriver());

			BaseTest.getLogger(BODepartmentListPage.class).info(CLASS_NAME + "" + "Enter Data Successfully");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "Unable to Enter Data");
			throw e;
		}
		try {
			waitForElementVisibility(exportIcon, TIMEOUT, DriverManager.getWebDriver());

			BaseTest.getLogger(BODepartmentListPage.class).info(CLASS_NAME + "" + "Enter Data Successfully");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "Unable to Enter Data");
			throw e;
		}
		try {
			waitForElementVisibility(gridIcon, TIMEOUT, DriverManager.getWebDriver());

			BaseTest.getLogger(BODepartmentListPage.class).info(CLASS_NAME + "" + "Enter Data Successfully");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "Unable to Enter Data");
			throw e;
		}

		try {
			waitForElementVisibility(docAddButton, TIMEOUT, DriverManager.getWebDriver());

			BaseTest.getLogger(BODepartmentListPage.class).info(CLASS_NAME + "" + "Enter Data Successfully");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "Unable to Enter Data");
			throw e;
		}

		try {
			waitForElementVisibility(docSearchBar, TIMEOUT, DriverManager.getWebDriver());

			BaseTest.getLogger(BODepartmentListPage.class).info(CLASS_NAME + "" + "Enter Data Successfully");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "Unable to Enter Data");
			throw e;
		}

		try {
			waitForElementVisibility(docSearchIcon, TIMEOUT, DriverManager.getWebDriver());

			BaseTest.getLogger(BODepartmentListPage.class).info(CLASS_NAME + "" + "Enter Data Successfully");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "Unable to Enter Data");
			throw e;
		}

		try {
			waitForElementVisibility(docRefreshIcon, TIMEOUT, DriverManager.getWebDriver());

			BaseTest.getLogger(BODepartmentListPage.class).info(CLASS_NAME + "" + "Enter Data Successfully");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "Unable to Enter Data");
			throw e;
		}

		try {
			waitForElementVisibility(docSettingIcon, TIMEOUT, DriverManager.getWebDriver());

			BaseTest.getLogger(BODepartmentListPage.class).info(CLASS_NAME + "" + "Enter Data Successfully");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "Unable to Enter Data");
			throw e;
		}

		try {
			waitForElementVisibility(docExportIcon, TIMEOUT, DriverManager.getWebDriver());

			BaseTest.getLogger(BODepartmentListPage.class).info(CLASS_NAME + "" + "Enter Data Successfully");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "Unable to Enter Data");
			throw e;
		}

		try {
			waitForElementVisibility(docEditIcon, TIMEOUT, DriverManager.getWebDriver());

			BaseTest.getLogger(BODepartmentListPage.class).info(CLASS_NAME + "" + "Enter Data Successfully");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "Unable to Enter Data");
			throw e;
		}

		try {
			waitForElementVisibility(docDeleteIcon, TIMEOUT, DriverManager.getWebDriver());

			BaseTest.getLogger(BODepartmentListPage.class).info(CLASS_NAME + "" + "Enter Data Successfully");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "Unable to Enter Data");
			throw e;
		}

		try {
			waitForElementVisibility(notesButton, TIMEOUT, DriverManager.getWebDriver());

			BaseTest.getLogger(BODepartmentListPage.class).info(CLASS_NAME + "" + "Enter Data Successfully");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "Unable to Enter Data");
			throw e;
		}
	}

//Created By Mohan on 26/03/2026
	public void clickOnPDFExportIcon() {
		try {
			waitForElementVisibility(pdfClick, TIMEOUT, DriverManager.getWebDriver());

			clickCustom(pdfClick, "This is PDF Export Icon", TIMEOUT, DriverManager.getWebDriver());
			BaseTest.getLogger(BODepartmentListPage.class)
					.info(CLASS_NAME + "" + "PDF Export Icon clicked Successfully");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "Unable to click on PDF Export Icon");
			throw e;
		}

	}

}
