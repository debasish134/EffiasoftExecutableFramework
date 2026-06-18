package commonClass;

import java.awt.AWTException;
import java.awt.MouseInfo;
import java.awt.Point;
import java.awt.PointerInfo;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.io.FileInputStream;
import java.security.SecureRandom;
import java.text.DateFormat;
import java.text.NumberFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Calendar;
//import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Properties;
//import java.util.Locale;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.github.javafaker.Faker;

import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class GenericMethods extends WebDriverUtility  {
	
	
	String TIMEOUT = new PropertyFileUtility().getPropertyFileData("timeout", IpathConstant.propertyFIlepath);

	 private static final Faker faker = new Faker(new Locale("en-IND")); // Indian locale
	public static void fn_Scroll_Full_Web_Page() {
		fnwait(1);
		JavascriptExecutor refJS = (JavascriptExecutor) DriverManager.getWebDriver();
		refJS.executeScript("window.scrollTo(0, document.body.scrollHeight)");
		fnwait(1);

	}
	
	
	
	
	 public static String generateCategoryName() {
	        // Example: "Fresh Veggies 843"
	        return faker.commerce().department() + " " + faker.number().digits(3);
	    }

	    /**
	     * Generates a random brand name.
	     * @return brand name string
	     */
	    public static String generateBrandName() {
	        // Example: "StarBazaar 932"
	        return faker.company().name() + " " + faker.number().digits(3);
	    }

	    /**
	     * Generates a random description for category or brand.
	     * @return description string
	     */
	    public static String generateDescription() {
	        return faker.lorem().sentence();
	    }
	
	
	

	// ------------------------------Common
	// Methods--------------------------------

	/*
	 * ConvertIntegerInToFloatAndString
	 * 
	 * @parameter: Integer number & afterDecimalDigitCount
	 */
	public static String fnFloatFormatter(String strStringNumber, int afterDecimalDigitCount) {
		String x = strStringNumber;
		float f = Float.parseFloat(x);
		NumberFormat floatformatter = NumberFormat.getInstance();
		floatformatter.setMaximumFractionDigits(afterDecimalDigitCount);
		floatformatter.setMinimumFractionDigits(afterDecimalDigitCount);
		return String.valueOf(floatformatter.format(f));
	}

	/*
	 * Generate Random Number
	 * 
	 * @parameter: Start number to End number (between this random number will be
	 * generated)
	 */
	public static String fnGenRandNumber(int max, int min) {
		Random rand = new Random();
		int randomnumber = rand.nextInt((max - min) + 1) + min;
		return String.valueOf(randomnumber);
	}

	/* @parameter - Time in seconds */
	public static void fnwait(int inputTimeInSeconds) {
		int getTimeInMilliSeconds = inputTimeInSeconds * 1000;
		try {
			Thread.sleep(getTimeInMilliSeconds);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

	/*
	 * Perform Explicit wait based on the locator value
	 * 
	 * @parameter: Locator name & Value
	 */
	public static WebElement fnExplicitWait(String waitLocatorNameNew, String waitLocatorValueNew) {
		WebDriverWait wait = new WebDriverWait(DriverManager.getWebDriver(), Duration.ofSeconds(20));
		WebElement refElementNew = null;

		switch (waitLocatorNameNew.toUpperCase().trim()) {
		case "ID":
			refElementNew = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id(waitLocatorValueNew)));
			break;
		case "NAME":
			refElementNew = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name(waitLocatorValueNew)));
			break;
		case "CLASSNAME":
			refElementNew = wait
					.until(ExpectedConditions.visibilityOfElementLocated(By.className(waitLocatorValueNew)));
			break;
		case "XPATH":
			refElementNew = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(waitLocatorValueNew)));
			break;
		case "LINKTEXT":
			refElementNew = wait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText(waitLocatorValueNew)));
			break;
		case "PARTIALLINKTEXT":
			refElementNew = wait
					.until(ExpectedConditions.visibilityOfElementLocated(By.partialLinkText(waitLocatorValueNew)));
			break;
		case "TAGNAME":
			refElementNew = wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName(waitLocatorValueNew)));
			break;
		case "CSSSELECTOR":
			refElementNew = wait
					.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(waitLocatorValueNew)));
			break;
		}
		return refElementNew;
	}

	/*
	 * Perform double click on element
	 * 
	 * @parameter: Element name, Wait time, Windows or Web
	 */
	public static void fn_ConditionalWaitForElement(String strWindowORWeb, WebElement ElementName, int intWaitTime) {
		WebDriverWait wait;
		switch (strWindowORWeb.trim().toLowerCase()) {
		case "windows":
			wait = new WebDriverWait(DriverManager.getWebDriver(), Duration.ofSeconds(intWaitTime));
			wait.until(ExpectedConditions.visibilityOf(ElementName));
			break;
		case "web":
			wait = new WebDriverWait(DriverManager.getWebDriver(), Duration.ofSeconds(intWaitTime));
			wait.until(ExpectedConditions.visibilityOf(ElementName));
			break;
		}
	}

	/*
	 * Perform double click on element
	 * 
	 * @parameter: Element name, Windows or Web
	 */
	public static void DoubleClickAction(String strWindowORWeb, WebElement element) {
		switch (strWindowORWeb.toLowerCase().trim()) {
		case "window":
			Actions win_Action = new Actions(DriverManager.getWebDriver()).doubleClick(element);
			win_Action.build().perform();
			break;
		case "web":
			Actions web_Action = new Actions(DriverManager.getWebDriver()).doubleClick(element);
			web_Action.build().perform();
			break;
		}
	}

	/*
	 * public static Date fnGetDateTimeValue(String elementName, String
	 * elementValue) throws java.text.ParseException { Date dtValue = null; dtValue
	 * = fnformatPrintDateTimeObject(driver.findElement(By.id(elementName)).
	 * getText()) ; return dtValue; }
	 */

	public static Date fnformatPrintDateTimeObject(String date) throws java.text.ParseException {
		SimpleDateFormat formatter;
		Date returnDate = new Date(0);
		Locale le = new Locale("en");

		if (date != null) {
			Calendar calendar = Calendar.getInstance();
			calendar.set(1900, Calendar.JANUARY, 1);
			date = Long.toString(calendar.getTimeInMillis());
		}
		formatter = new SimpleDateFormat("dd-MMM-yyyy HH:mm:ss", le);
		returnDate = (Date) formatter.parse(date);

		return returnDate;
	}

	public static String fnGetCurrentDate() {
		SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/YYYY");
		Date date = new Date();
		String formatdate = dateFormat.format(date).replace("/", "_").replace(" ", "_").replace(":", "_");

		return formatdate;

	}

	public static String fnformatPrintDateObject(String date, String strExcelDateFormat)
			throws java.text.ParseException {

		// This object can interpret strings representing dates in the format
		// MM/dd/yyyy
		DateFormat df = new SimpleDateFormat(strExcelDateFormat);

		// Convert from String to Date
		Date startDate = df.parse(date);

		/*
		 * // Print the date, with the default formatting. // Here, the important thing
		 * to note is that the parts of the date // were correctly interpreted, such as
		 * day, month, year etc.
		 * System.out.println("Date, with the default formatting: " + startDate);
		 */

		/*
		 * // Once converted to a Date object, you can convert // back to a String using
		 * any desired format. String startDateString1 = df.format(startDate);
		 * System.out.println( "Date in format MM/dd/yyyy: " + startDateString1);
		 */

		// Converting to String again, using an alternative format
		DateFormat df2 = new SimpleDateFormat("dd-MMM-yy");
		String startDateString2 = df2.format(startDate);
		// System.out.println("Date in format dd/MM/yyyy: " + startDateString2);

		return startDateString2;

	}

	public static String fnformatPrintDateTimeObject(String date, String strExcelDateFormat) throws ParseException {

		// This object can interpret strings representing dates in the format
		// MM/dd/yyyy
		DateFormat df = new SimpleDateFormat(strExcelDateFormat);

		// Convert from String to Date
		Date startDate = df.parse(date);

		// Converting to String again, using an alternative format
		DateFormat df2 = new SimpleDateFormat("dd-MM-yy hh:mm a");
		String startDateString2 = df2.format(startDate);

		return startDateString2;

	}

	// -----------------------------JavaScript
	// Methods-----------------------------

	public static void fn_WebElement_Highlight(String strWindowORWeb, WebElement element) {
		switch (strWindowORWeb.toLowerCase().trim()) {
		case "window":
			JavascriptExecutor refJS_Win = (JavascriptExecutor)DriverManager.getWebDriver() ;
			refJS_Win.executeScript("arguments[0].setAttribute('style','border: solid 5px red');", element);
			break;
		case "web":
			JavascriptExecutor refJS_Web = (JavascriptExecutor) DriverManager.getWebDriver();
			refJS_Web.executeScript("arguments[0].setAttribute('style', 'background: yellow; border: 2px solid red;');",
					element);
			break;
		}
	}
	

	public static void fn_Scroll_Web_Page(WebElement element) {
		fnwait(1);
		JavascriptExecutor refJS = (JavascriptExecutor) DriverManager.getWebDriver();
		refJS.executeScript("arguments[0].scrollIntoView();", element);
		fnwait(1);
	}

	// -----------------------------Only for Back
	// Office----------------------------
	public static void fn_SetDropdownBoxValue(WebElement element, String strdropdownValue) {
		fn_Scroll_Web_Page(element);
		if (element.isDisplayed()) {
			if (element.isEnabled()) {
				fn_WebElement_Highlight("Web", element);
				if (strdropdownValue != null) {
					element.click();
					GenericMethods.fnwait(3);
					element.clear();
					GenericMethods.fnwait(5);
					element.sendKeys(strdropdownValue);
					GenericMethods.fnwait(4);
					element.sendKeys(Keys.BACK_SPACE);
					GenericMethods.fnwait(4);
					element.sendKeys(Keys.ARROW_DOWN);
					GenericMethods.fnwait(4);
					element.sendKeys(Keys.RETURN);
					GenericMethods.fnwait(5);
				}
			} else {
				//fnWriteSteps("Fail", element + " is not enable on UI");
				//TakeScreenshots.fn_take_Screenshot_Web(element + " is not enable");
			}
		} else {
			//fnWriteSteps("Fail", element + " is not visible on UI");
			//TakeScreenshots.fn_take_Screenshot_Web(element + " is not visible");
		}
	}
	
	
	
	
	
	
	//Created By debasish
	
	public static void fn_NewSetDropdownBoxValue(WebElement element, String value) {
	    try {
	        if (element.isDisplayed() && element.isEnabled()) {
	            JavascriptExecutor js = (JavascriptExecutor) DriverManager.getWebDriver();
	            js.executeScript("arguments[0].scrollIntoView(true);", element);
	            js.executeScript("arguments[0].click();", element);
	            GenericMethods.fnwait(3);

	            element.sendKeys(Keys.CONTROL + "a");
	            element.sendKeys(Keys.DELETE);
	            GenericMethods.fnwait(3);
	            element.sendKeys(value);
	        } else {
	            //BaseTest.getLogger(getClass()).error("Element not interactable: " + element);
	        }
	    } catch (Exception e) {
	        //BaseTest.getLogger(getClass()).error("Unable to set dropdown value: " + e.getMessage());
	    }
	}

	
	
	public static void fn_SetDropdownBoxValue1(WebElement element, String strdropdownValue) {
		fn_Scroll_Web_Page(element);
		if (element.isDisplayed()) {
			if (element.isEnabled()) {
				fn_WebElement_Highlight("Web", element);
				if (strdropdownValue != null) {
					element.click();
					GenericMethods.fnwait(3);
					element.clear();
					GenericMethods.fnwait(5);
					element.sendKeys(strdropdownValue);
					GenericMethods.fnwait(4);
					element.sendKeys(Keys.BACK_SPACE);
					GenericMethods.fnwait(5);
					element.sendKeys(Keys.ARROW_DOWN);
					element.sendKeys(Keys.ARROW_DOWN);
					GenericMethods.fnwait(4);
					element.sendKeys(Keys.RETURN);
					GenericMethods.fnwait(5);
				}
			} else {
				//fnWriteSteps("Fail", element + " is not enable on UI");
				//TakeScreenshots.fn_take_Screenshot_Web(element + " is not enable");
			}
		} else {
			//fnWriteSteps("Fail", element + " is not visible on UI");
			//TakeScreenshots.fn_take_Screenshot_Web(element + " is not visible");
		}
	}
	
	
	

	public static void fn_SetTextBoxValue(WebElement element, String strTextFieldValue) {

		// fn_Scroll_Web_Page(element);
		if (element.isDisplayed()) {
			if (element.isEnabled()) {
				fn_WebElement_Highlight("Web", element);

				if (strTextFieldValue != null) {
					GenericMethods.fnwait(1);
					element.click();
					GenericMethods.fnwait(1);
					element.clear();
					GenericMethods.fnwait(5);
					element.sendKeys(strTextFieldValue);
				}
			} else {
				//fnWriteSteps("Fail", element + " is not enable on UI");
				//TakeScreenshots.fn_take_Screenshot_Web(element + " is not enable");
			}
		} else {
			//fnWriteSteps("Fail", element + " is not visible on UI");
			//TakeScreenshots.fn_take_Screenshot_Web(element + " is not visible");
		}
	}
	
	public static void fn_EnterTextBoxValue(WebElement element, String strTextFieldValue) {

		// fn_Scroll_Web_Page(element);
		if (element.isDisplayed()) {
			if (element.isEnabled()) {
				fn_WebElement_Highlight("Web", element);

				if (strTextFieldValue != null) {
					GenericMethods.fnwait(1);
					element.click();
					GenericMethods.fnwait(1);
					element.clear();
					GenericMethods.fnwait(5);
					element.sendKeys(strTextFieldValue);
					element.sendKeys(Keys.ENTER);
				}
			}
		}
	}
	
	
	
	
	public static void fn_NewSetTextBoxValue(WebElement element, String strTextFieldValue) {

		// fn_Scroll_Web_Page(element);
		if (element.isDisplayed()) {
			if (element.isEnabled()) {
				fn_WebElement_Highlight("Web", element);

				if (strTextFieldValue != null) {
					GenericMethods.fnwait(1);
					element.click();
//					GenericMethods.fnwait(1);
//					element.clear();
					GenericMethods.fnwait(5);
					element.sendKeys(strTextFieldValue);
				}
			} else {
				//fnWriteSteps("Fail", element + " is not enable on UI");
				//TakeScreenshots.fn_take_Screenshot_Web(element + " is not enable");
			}
		} else {
			//fnWriteSteps("Fail", element + " is not visible on UI");
			//TakeScreenshots.fn_take_Screenshot_Web(element + " is not visible");
		}
	}
	
	
	 private static final String CHARACTERS = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
	    private static final SecureRandom RANDOM = new SecureRandom();
	 public static String generateCouponCode(int length) {
		 
	        StringBuilder coupon = new StringBuilder(length);
	        for (int i = 0; i < length; i++) {
	            int index = RANDOM.nextInt(CHARACTERS.length());
	            coupon.append(CHARACTERS.charAt(index));
	        }
	        return coupon.toString();
	    }

	public static void fn_SetDecimalBoxValue(WebElement element, String strDecimalFieldValue) {
		fn_Scroll_Web_Page(element);
		if (element.isDisplayed()) {
			if (element.isEnabled()) {
				fn_WebElement_Highlight("Web", element);
				if (strDecimalFieldValue != null) {
					element.click();
					element.clear();
					GenericMethods.fnwait(1);
					String strDecimalFieldValue_C = GenericMethods.fnFloatFormatter(strDecimalFieldValue, 2);
					element.sendKeys(strDecimalFieldValue_C);
				}
			} else {
				//fnWriteSteps("Fail", element + " is not enable on UI");
				//TakeScreenshots.fn_take_Screenshot_Web(element + " is not enable");
			}
		} else {
			//fnWriteSteps("Fail", element + " is not visible on UI");
			//TakeScreenshots.fn_take_Screenshot_Web(element + " is not visible");
		}
	}

	public static void fn_SetActionOnCheckBoxTypeField(WebElement element, String strCheckBoxStatus) {
		fn_Scroll_Web_Page(element);
		if (element.isDisplayed()) {
			if (element.isEnabled()) {
				if (strCheckBoxStatus != null) {
					switch (strCheckBoxStatus.trim().toLowerCase()) {
					case "check":
						if (element.getAttribute("class").contains("Checked")) {
							// no action required as the element default status
							// & user requirement are same.
						} else {
							fn_WebElement_Highlight("Web", element);
							element.click();
						}
						break;
					case "uncheck":
						if (element.getAttribute("class").contains("Unchecked")) {
							// no action required as the element default status
							// & user requirement are same.
						} else {
							fn_WebElement_Highlight("Web", element);
							element.click();
						}
						break;
					}
				}
			} else {
				//fnWriteSteps("Fail", element + " is not enable on UI");
				//TakeScreenshots.fn_take_Screenshot_Web(element + " is not enable");
			}
		} else {
			//fnWriteSteps("Fail", element + " is not visible on UI");
			//TakeScreenshots.fn_take_Screenshot_Web(element + " is not visible");
		}
	}

	public static void fn_UploadFile(WebElement element, String strFilePath) {
		fn_Scroll_Web_Page(element);
		if (element.isDisplayed()) {
			if (element.isEnabled()) {
				fn_WebElement_Highlight("Web", element);
				fnwait(2);
				element.click();
				fnwait(5);
				if (strFilePath != null) {
					System.out.println(strFilePath);
					element.sendKeys(strFilePath);
					fnwait(5);
					element.sendKeys(Keys.ENTER);
					fnwait(5);
				}
			} else {
				//fnWriteSteps("Fail", element + " is not enable on UI");
				//TakeScreenshots.fn_take_Screenshot_Web(element + " is not enable");
			}
		} else {
			//fnWriteSteps("Fail", element + " is not visible on UI");
			//TakeScreenshots.fn_take_Screenshot_Web(element + " is not visible");
		}
	}

	public static void fn_SearchRecordFromList(WebElement eleSearchBox, WebElement eleSearchIcon,
			String strSearchKeyword) {
		if (eleSearchBox.isDisplayed()) {
			if (eleSearchBox.isEnabled()) {
				eleSearchBox.click();
				GenericMethods.fnwait(2);
				eleSearchBox.clear();
				GenericMethods.fnwait(10);
				eleSearchBox.sendKeys(strSearchKeyword);
				GenericMethods.fnwait(10);
				if (eleSearchIcon.isDisplayed()) {
					if (eleSearchIcon.isEnabled()) {
						eleSearchIcon.click();
						GenericMethods.fnwait(5);
					} else {
						//fnWriteSteps("Fail", eleSearchIcon + " is not enable on UI");
						//TakeScreenshots.fn_take_Screenshot_Web(eleSearchIcon + " is not enable");
					}
				} else {
					//fnWriteSteps("Fail", eleSearchIcon + " is not enable on UI");
					//TakeScreenshots.fn_take_Screenshot_Web(eleSearchIcon + " is not enable");
				}
			} else {
				//fnWriteSteps("Fail", eleSearchBox + " is not enable on UI");
				//TakeScreenshots.fn_take_Screenshot_Web(eleSearchBox + " is not enable");
			}
		} else {
			//fnWriteSteps("Fail", eleSearchBox + " is not enable on UI");
			//TakeScreenshots.fn_take_Screenshot_Web(eleSearchBox + " is not enable");
		}
	}

	// Methods to verify field value correctly saved or Not.
	public static void fn_VerifyTextFieldValue(WebElement element, String strExcelValue) {
		fn_Scroll_Web_Page(element);
		if (strExcelValue != null) {
			if (element.isDisplayed()) {
				GenericMethods.fn_WebElement_Highlight("Web", element);
				if (element.getAttribute("value").equals(strExcelValue)) {
					//fnWriteSteps("Pass", element + " field value is saved successfully");
				} else {
					//fnWriteSteps("Fail", element + " field value is not saved");
					//TakeScreenshots.fn_take_Screenshot_Web(element + "Value didn't save successfully");
				}
			} else {
				//fnWriteSteps("Fail", element + " is not displayed on UI");
			}
		}
	}

	public static void fn_VerifyCurrencyFieldValue(WebElement element, String strExcelValue) {
		fn_Scroll_Web_Page(element);
		if (strExcelValue != null) {
			if (element.isDisplayed()) {
				GenericMethods.fn_WebElement_Highlight("Web", element);
				if (element.getAttribute("value").substring(1).equals(strExcelValue)) {
					//fnWriteSteps("Pass", element + " field value is saved successfully");
				} else {
					//fnWriteSteps("Fail", element + " field value is not saved");
					//TakeScreenshots.fn_take_Screenshot_Web(element + "Value didn't save successfully");
				}
			} else {
				//fnWriteSteps("Fail", element + " is not displayed on UI");
			}
		}
	}

	public static void fn_VerifyDecimalCurrencyFieldValue(WebElement element, String strExcelValue) {
		fn_Scroll_Web_Page(element);
		if (strExcelValue != null) {
			if (element.isDisplayed()) {
				GenericMethods.fn_WebElement_Highlight("Web", element);
				String strExcelValue_C = GenericMethods.fnFloatFormatter(strExcelValue, 2);
				if (element.getAttribute("value").substring(1).equals(strExcelValue_C)) {
					//fnWriteSteps("Pass", element + " field value is saved successfully");
				} else {
					//fnWriteSteps("Fail", element + " field value is not saved");
					//TakeScreenshots.fn_take_Screenshot_Web(element + "Value didn't save successfully");
				}
			} else {
				//fnWriteSteps("Fail", element + " is not displayed on UI");
			}
		}
	}

	public static void fn_VerifyDecimalFieldValue(WebElement element, String strExcelValue) {
		fn_Scroll_Web_Page(element);
		if (strExcelValue != null) {
			if (element.isDisplayed()) {
				GenericMethods.fn_WebElement_Highlight("Web", element);
				String strExcelValue_C = GenericMethods.fnFloatFormatter(strExcelValue, 2);
				if (element.getAttribute("value").equals(strExcelValue_C)) {
					//fnWriteSteps("Pass", element + " field value is saved successfully");
				} else {
					//fnWriteSteps("Fail", element + " field value is not saved");
					//TakeScreenshots.fn_take_Screenshot_Web(element + "Value didn't save successfully");
				}
			} else {
				//fnWriteSteps("Fail", element + " is not displayed on UI");
			}
		}
	}

	public static void fn_VerifyCheckFieldValue(WebElement element, WebElement element_value, String strExcelValue) {
		fn_Scroll_Web_Page(element);
		if (strExcelValue != null) {
			if (element.isDisplayed()) {
				GenericMethods.fn_WebElement_Highlight("Web", element);
				String CheckBoxValue = element_value.getAttribute("value").toLowerCase().trim();
				switch (CheckBoxValue) {
				case "c":
					if (strExcelValue.toLowerCase().trim().equals("check")) {
						//fnWriteSteps("Pass", element + " field value saved successfully");
					} else {
						//fnWriteSteps("Fail", element + " field value is not saved successfully");
					}
					break;
				case "u":
					if (strExcelValue.toLowerCase().trim().equals("uncheck")) {
						//fnWriteSteps("Pass", element + " field value saved successfully");
					} else {
						//fnWriteSteps("Fail", element + " field value is not saved successfully");
					}
					break;
				case "i":
					if (strExcelValue.toLowerCase().trim().equals("uncheck")) {
						//fnWriteSteps("Pass", element + " field value saved successfully");
					} else {
						//fnWriteSteps("Fail", element + " field value is not saved successfully");
					}
					break;
				}
			} else {
				//fnWriteSteps("Fail", element + " is not displayed on UI");
			}
		}
	}

	
	public static void fn_VerifyCheckFieldValueUsingText(WebElement element, WebElement element_value, String strExcelValue) {
		fn_Scroll_Web_Page(element);
		if (strExcelValue != null) {
			if (element.isDisplayed()) {
				GenericMethods.fn_WebElement_Highlight("Web", element);
				String CheckBoxValue = element_value.getText().toLowerCase().trim();
				switch (CheckBoxValue) {
				case "c":
					if (strExcelValue.toLowerCase().trim().equals("check")) {
						//fnWriteSteps("Pass", element + " field value saved successfully");
					} else {
						//fnWriteSteps("Fail", element + " field value is not saved successfully");
					}
					break;
				case "u":
					if (strExcelValue.toLowerCase().trim().equals("uncheck")) {
						//fnWriteSteps("Pass", element + " field value saved successfully");
					} else {
						//fnWriteSteps("Fail", element + " field value is not saved successfully");
					}
					break;
				case "i":
					if (strExcelValue.toLowerCase().trim().equals("uncheck")) {
						//fnWriteSteps("Pass", element + " field value saved successfully");
					} else {
						//fnWriteSteps("Fail", element + " field value is not saved successfully");
					}
					break;
				}
			} else {
				//fnWriteSteps("Fail", element + " is not displayed on UI");
			}
		}
	}

	
	
	
	// Common methods for each web page to search record & perform some action
	public static void fn_Search_And_Edit_Record_From_MasterDataGrid(WebElement eleSearchBox, WebElement eleSearchIcon,
			String strSearchKeyword, String MainTableGrid_Xpath, int intColumnNumberBasedOnSearchKeywordWork) {
		// fn_SearchRecordFromList(eleSearchBox, eleSearchIcon,
		// strSearchKeyword);
		String elementMainTableRowID = MainTableGrid_Xpath + "//tr[2]";
		WebElement elementTableGrid = DriverManager.getWebDriver().findElement(By.xpath(MainTableGrid_Xpath));
		WebElement elementTableRow = DriverManager.getWebDriver().findElement(By.xpath(elementMainTableRowID));
		List<WebElement> arrayTableRow = elementTableGrid.findElements(By.tagName("tr"));
		List<WebElement> arrayTableColumn = elementTableRow.findElements(By.tagName("td"));
		int intRowActionColumnPosition = arrayTableColumn.size();
		for (int RowNum = 1; RowNum <= arrayTableRow.size(); RowNum++) {
			String rowWiseXpathID = MainTableGrid_Xpath + "//tr[" + RowNum + "]//td["
					+ intColumnNumberBasedOnSearchKeywordWork + "]";
			WebElement rowColumnElement = elementTableGrid.findElement(By.xpath(rowWiseXpathID));
			if (rowColumnElement.getText().toLowerCase().equals(strSearchKeyword.toLowerCase().trim())) {
				rowColumnElement.click();
				String rowColumnElementID = MainTableGrid_Xpath + "//tr[" + RowNum + "]//td["
						+ intRowActionColumnPosition + "]//a[1]";
				WebElement btnEdit = elementTableGrid.findElement(By.xpath(rowColumnElementID));
				btnEdit.click();
				GenericMethods.fnwait(10);
			}
		}
	}

	public static void fn_Search_And_Delete_Record_From_MasterDataGrid(WebElement eleSearchBox,
			WebElement eleSearchIcon, String strSearchKeyword, String MainTableGrid_Xpath,
			int intColumnNumberBasedOnSearchKeywordWork) {
		// fn_SearchRecordFromList(eleSearchBox, eleSearchIcon,
		// strSearchKeyword);
		String elementMainTableRowID = MainTableGrid_Xpath + "//tr[1]";
		WebElement elementTableGrid = DriverManager.getWebDriver().findElement(By.xpath(MainTableGrid_Xpath));
		WebElement elementTableRow = DriverManager.getWebDriver().findElement(By.xpath(elementMainTableRowID));
		List<WebElement> arrayTableRow = elementTableGrid.findElements(By.tagName("tr"));
		List<WebElement> arrayTableColumn = elementTableRow.findElements(By.tagName("td"));

		int intRowActionColumnPosition = arrayTableColumn.size();
		for (int RowNum = 1; RowNum <= arrayTableRow.size(); RowNum++) {
			String rowWiseXpathID = MainTableGrid_Xpath + "//tr[" + RowNum + "]//td["
					+ intColumnNumberBasedOnSearchKeywordWork + "]";
			WebElement rowColumnElement = elementTableGrid.findElement(By.xpath(rowWiseXpathID));
			if (rowColumnElement.getText().toLowerCase().equals(strSearchKeyword.toLowerCase().trim())) {
				rowColumnElement.click();
				String rowColumnElementID = MainTableGrid_Xpath + "//tr[" + RowNum + "]//td["
						+ intRowActionColumnPosition + "]//a[2]";
				WebElement btnDelete = elementTableGrid.findElement(By.xpath(rowColumnElementID));
				btnDelete.click();
				GenericMethods.fnwait(5);
			}
		}
	}

	public static boolean fn_Search_And_Verify_Record_Exist_Or_Not(WebElement eleSearchBox, WebElement eleSearchIcon,
			String strSearchKeyword, String MainTableGrid_Xpath, int intColumnNumberBasedOnSearchKeywordWork) {
		boolean boolRecordExist = false;
		fn_SearchRecordFromList(eleSearchBox, eleSearchIcon, strSearchKeyword);
		WebElement elementTableGrid = DriverManager.getWebDriver().findElement(By.xpath(MainTableGrid_Xpath));
		List<WebElement> arrayTableRow = elementTableGrid.findElements(By.tagName("tr"));
		for (int RowNum = 1; RowNum <= arrayTableRow.size(); RowNum++) {
			String rowWiseXpathID = MainTableGrid_Xpath + "//tr[" + RowNum + "]//td["
					+ intColumnNumberBasedOnSearchKeywordWork + "]";
			WebElement rowColumnElement = elementTableGrid.findElement(By.xpath(rowWiseXpathID));
			if (rowColumnElement.getText().trim().equalsIgnoreCase(strSearchKeyword.trim())) {
				rowColumnElement.click();
				boolRecordExist = true;
			}
		}
		return boolRecordExist;
	}

	public static boolean fn_Wait_For_LoadingPanel_Disappear(int intSeconds, By WebElementLocator) {
		WebDriverWait refDisappearWait = new WebDriverWait(DriverManager.getWebDriver(), Duration.ofSeconds(intSeconds));
		boolean element = refDisappearWait.until(ExpectedConditions.invisibilityOfElementLocated(WebElementLocator));
		return element;
	}

	public static void fn_ConditionalWaitForElementToDisappear(String strWindowORWeb, String strElementLocatorID,
			int intWaitTime) {
		WebDriverWait wait;
		switch (strWindowORWeb.trim().toLowerCase()) {
		case "windows":
			wait = new WebDriverWait(DriverManager.getWebDriver(), Duration.ofSeconds(intWaitTime));
			wait.until(ExpectedConditions.invisibilityOfElementWithText(By.id(strElementLocatorID), "Loading Panel"));
			break;
		}
	}

	// verification is pending
	public static void fn_Search_And_Select_Row_From_MasterDataGrid(WebElement eleSearchBox, WebElement eleSearchIcon,
			String strSearchKeyword, String MainTableGrid_Xpath, int intColumnNumberBasedOnSearchKeywordWork) {

		fn_SearchRecordFromList(eleSearchBox, eleSearchIcon, strSearchKeyword);

		// String elementMainTableRowID = MainTableGrid_Xpath + "//tr[1]";
		WebElement elementTableGrid = DriverManager.getWebDriver().findElement(By.xpath(MainTableGrid_Xpath));
		// WebElement elementTableRow =
		// DriverManager.getWebDriver().findElement(By.xpath(elementMainTableRowID));
		List<WebElement> arrayTableRow = elementTableGrid.findElements(By.tagName("tr"));
		// List<WebElement> arrayTableColumn =
		// elementTableRow.findElements(By.tagName("td"));

		// int intRowActionColumnPosition = arrayTableColumn.size();
		for (int RowNum = 1; RowNum <= arrayTableRow.size(); RowNum++) {
			String rowWiseXpathID = MainTableGrid_Xpath + "//tr[" + RowNum + "]//td["
					+ intColumnNumberBasedOnSearchKeywordWork + "]";
			WebElement rowColumnElement = elementTableGrid.findElement(By.xpath(rowWiseXpathID));
			if (rowColumnElement.getText().toLowerCase().equals(strSearchKeyword.toLowerCase().trim())) {
				/*
				 * String rowColumnElementID = MainTableGrid_Xpath + "//tr[" + RowNum + "]//td["
				 * + intRowActionColumnPosition + "]//a[1]"; WebElement btnEdit =
				 * elementTableGrid.findElement(By.xpath(rowColumnElementID)); btnEdit.click();
				 */
				GenericMethods.fnwait(10);
			}
		}
	}

	// --------------------------Only for Windows
	// App-------------------------------

	/*
	 * 28-June-18-----Added by Moumita
	 * 
	 * @purpose: To delete the record by delete icon from master page
	 * 
	 * @Parameter: element
	 */
	public static void fnVerifyMasterRecordDelete(WebElement element) {
		GenericMethods.fnwait(1);
		element.click();
		PointerInfo a1 = MouseInfo.getPointerInfo();
		Point b1 = a1.getLocation();
		GenericMethods.fnwait(1);
		int x1 = (int) b1.getX();
		GenericMethods.fnwait(1);
		int y1 = (int) b1.getY();

		Robot r1;
		try {
			r1 = new Robot();
			r1.mouseMove(x1 + 420, y1 - 200);
		} catch (AWTException e) {
			e.printStackTrace();
		}
		GenericMethods.fnwait(1);
		Actions builder1 = new Actions(DriverManager.getWebDriver());
		builder1.click().build().perform();
	}
	//added by manjuna 
	//uploading file by using ROBOT class 
	public static void fn_Verifly_UploadFile(String UpLoadPath) {
		StringSelection selection = new StringSelection(UpLoadPath);
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(selection, null);
		Robot robot;
		try {
			
			fnwait(1);
			robot = new Robot();
			robot.delay(2000);
			robot.keyPress(KeyEvent.VK_CONTROL);
			robot.keyPress(KeyEvent.VK_V);
			robot.keyRelease(KeyEvent.VK_CONTROL);
			robot.keyRelease(KeyEvent.VK_K);
			robot.setAutoDelay(1000);
			robot.keyPress(KeyEvent.VK_ENTER);
			robot.keyRelease(KeyEvent.VK_ENTER);
		} catch (AWTException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}
	//added by manjuna 
	//checking the values in check box
	public static void fn_Check_CheckBox(WebElement element, String strValidation) {
		if (element.isEnabled() && element.isDisplayed()) {
			if (strValidation.trim().equalsIgnoreCase("yes")) {
				if (element.getAttribute("class").contains("Unchecked")) {
					element.click();
				} 
			} else {
				if (element.getAttribute("class").contains("Unchecked")) {
				} else {
					element.click();
				}
			}

		}
	}

	public static String getPropertyValue(String key) {

		String value = null;
		Properties prop = null;
		FileInputStream refprop = null;
		try {
			prop = new Properties();
			refprop = new FileInputStream(System.getProperty("user.dir") + "\\Properties\\configure.properties");
			prop.load(refprop);
			value = prop.getProperty(key);

		} catch (Exception e) {
			e.printStackTrace();
			// TODO: handle exception
		}

		return value;
	}

	public static String currentDate() {
		Date date = Calendar.getInstance().getTime();
		DateFormat dateFormat = new SimpleDateFormat("yyyy-M-dd hh:mm:ss");
		String strDate = dateFormat.format(date);
		String format = strDate.replace(" ", "_").replace(":", "_");
		return format;

	}

	public static void select_Drop_Down_Value(WebElement element, String strDropDownValue) {
		try {
			GenericMethods.fnwait(4);
			fn_WebElement_Highlight("Web", element);
			fnwait(3);
			element.click();
			fnwait(3);
			element.clear();
			fnwait(6);
			element.sendKeys(strDropDownValue);
			fnwait(5);
			element.sendKeys(Keys.ARROW_DOWN);
			fnwait(3);
			element.sendKeys(Keys.ENTER);
			fnwait(3);
		} catch (Exception e) {
			e.printStackTrace(); // TODO: handle exception
		}
	}
	
	
	public static void select_NewDrop_Down_Value(WebElement element, String strDropDownValue) {
		try {
			
			GenericMethods.fnwait(4);
			fn_WebElement_Highlight("Web", element);
			fnwait(3);
			element.click();
			fnwait(6);
			element.sendKeys(strDropDownValue);
			fnwait(5);
			GenericMethods.fn_ConditionalWaitForElement("web", DriverManager.getWebDriver().findElement(By.xpath("//p[text()='"+strDropDownValue+"']")), 30);
			

			DriverManager.getWebDriver().findElement(By.xpath("//p[text()='"+strDropDownValue+"']")).click();
			fnwait(3);
//			element.sendKeys(Keys.ARROW_DOWN);
//			fnwait(3);
//			element.sendKeys(Keys.ENTER);
			fnwait(3);
			

	        //BaseTest.getLogger(getClass()).info("Dropdown value '" + strDropDownValue + "' selected successfully");
		} catch (Exception e) {
			//BaseTest.getLogger(getClass()).error("Failed to select dropdown value: " + e.getMessage());

			e.printStackTrace(); // TODO: handle exception
			throw e;
		}
	}
	

	public static boolean vochure_Creation_Validation(String Vochure) {
		System.out.println(Vochure);

		if (!Vochure.equals(null) && !Vochure.equals("")) {
			return true;
		}
		return false;
	}

	public static void validate_Vochure_Deletion(String strVochure, String strRemarks) {
		WebElement searchBox = DriverManager.getWebDriver().findElement(By.xpath("//input[@id='body_ParentGrid_txt_CustomSearch_I']"));
		WebElement btnDelete = DriverManager.getWebDriver().findElement(By.xpath("//img[@id='body_ParentGrid_ctl00_btnDeleteImg']"));
		fn_SetTextBoxValue(searchBox, strVochure);

		fnwait(6);
		String actual = DriverManager.getWebDriver()
				.findElement(By.xpath("//table[@id='body_ParentGrid_appGrid_DXMainTable']//tr[2]//td[2]")).getText()
				.trim();
		if (actual.equals(strVochure.trim())) {
			DriverManager.getWebDriver().findElement(By.xpath("//table[@id='body_ParentGrid_appGrid_DXMainTable']//tr[2]//td[1]"))
					.click();
		}
		btnDelete.click();
		fnwait(2);
		DriverManager.getWebDriver().findElement(By.xpath("//img[@id='body_appConfirm_btnConfirmImg']")).click();
		fnwait(2);
		DriverManager.getWebDriver().findElement(By.xpath("//textarea[@id='body_remarks_popupDeleteRemarks_txt_Remarks_I']"))
				.sendKeys(strRemarks);
		fnwait(2);
		DriverManager.getWebDriver().findElement(By.xpath("//img[@id='body_remarks_popupDeleteRemarks_TPCFCm1_btnSaveImg']")).click();
		fnwait(4);
	}

	public static void fn_Search_Vochure_From_Grid(String strVochure) {
		WebElement searchBox = DriverManager.getWebDriver().findElement(By.xpath("//input[@id='body_ParentGrid_txt_CustomSearch_I']"));
		fnwait(2);
		searchBox.clear();
		searchBox.sendKeys(strVochure.trim());
		// fn_SetTextBoxValue(searchBox, strVochure.trim());
		fnwait(5);
		String actual = DriverManager.getWebDriver().findElement(By.xpath("//td[@id='body_ParentGrid_appGrid_tccell0_2']//div//div"))
				.getAttribute("title").trim();
		if (actual.equals(strVochure.trim())) {
			DriverManager.getWebDriver().findElement(By.xpath("//span[@id='body_ParentGrid_appGrid_DXSelBtn0_D']")).click();
			fnwait(2);
		}

	}

	public static void Modification_Deletion(String Modification) {
		switch (Modification.trim()) {
		case "Edit":
			WebElement edit = DriverManager.getWebDriver().findElement(By.xpath("//img[@onclick='gridEditButtonClick(1);']"));
			fn_Scroll_Web_Page(edit);
			edit.click();
			GenericMethods.fnwait(2);
			break;
		case "Delete":
			GenericMethods.fn_Scroll_Full_Web_Page();
			fnwait(2);
			DriverManager.getWebDriver().findElement(By.xpath("//img[@onclick='gridDeleteButtonClick(2);']")).click();
			fnwait(2);
			DriverManager.getWebDriver().findElement(By.xpath("//img[@src='/Images/ActionIcons/yes.png']")).click();
			fnwait(2);
			break;
		}
	}

	public static boolean vochure_Deletion_Validation(String vochure) {
		WebElement searchBox = DriverManager.getWebDriver().findElement(By.xpath("//input[@id='body_ParentGrid_txt_CustomSearch_I']"));
		fn_SetTextBoxValue(searchBox, vochure);
		fnwait(6);
		boolean result = true;
		List<WebElement> vochures = DriverManager.getWebDriver()
				.findElements(By.xpath("//table[@id='body_ParentGrid_appGrid_DXMainTable']//tr[2]//td"));
		for (int i = 0; i < vochures.size(); i++) {
			if (vochures.get(i).getText().trim().equals(vochure.trim())) {
				result = false;
				break;
			}
		}
		return result;

	}

	public static boolean validation_For_Deleted_Content(String searchItem) {
		WebElement searchBox = DriverManager.getWebDriver().findElement(By.xpath("//input[@id='body_ParentGrid_txt_CustomSearch_I']"));
		fn_SetTextBoxValue(searchBox, searchItem);
		fnwait(2);
		String expected = "No data to display";
		String actual = DriverManager.getWebDriver().findElement(By.xpath("//tr[@id='body_ParentGrid_appGrid_DXEmptyRow']//td//div"))
				.getText().trim();
		if (actual.contains(expected)) {
			return true;
		}
		return false;
	}

	public static void select_Standard_Home_Delivery_Sales_Order_Type(String strSalesOrderType) {
		WebElement dropDown = DriverManager.getWebDriver()
				.findElement(By.xpath("//input[@id='body_lookup_SOTypeCode_callbackFields_txt_TextField_I']"));
		fnwait(3);
		dropDown.clear();
		fnwait(3);
		dropDown.sendKeys(strSalesOrderType);
		fnwait(4);
		dropDown.sendKeys(Keys.ARROW_DOWN);
		fnwait(2);
		dropDown.sendKeys(Keys.ENTER);
		fnwait(2);

	}
	//added by manjuna 
	public static void payment_Disbursement_Page(String strPaymentType, String Payment, String strAmount) {
		DriverManager.getWebDriver().switchTo().frame("childPopup_CIF-1");
		switch (strPaymentType.trim()) {
		case "Payment Collection":
			WebElement payment = DriverManager.getWebDriver().findElement(By.xpath("//input[@id='body_pageHeader_txt_Amount_I']"));

			WebElement cashPayment = DriverManager.getWebDriver().findElement(By.xpath("//div[@id='body_pageHeader_Cash_CD']"));
			GenericMethods.fn_ConditionalWaitForElement("Web", payment, 10);
			payment.getAttribute("value").trim();
			if (Payment.trim().equals("Partial Payment")) {
				GenericMethods.fn_SetTextBoxValue(payment, strAmount);
			}

			GenericMethods.fn_ConditionalWaitForElement("Web", cashPayment, 10);
			GenericMethods.fn_WebElement_Highlight("web", cashPayment);
			JavascriptExecutor js = (JavascriptExecutor) DriverManager.getWebDriver();
			js.executeScript("arguments[0].click();", cashPayment);
			GenericMethods.fnwait(4);
			DriverManager.getWebDriver().findElement(By.xpath("//img[@id='body_pageHeader_btnSaveImg']")).click();
			if (Payment.trim().equals("Partial Payment")) {
				GenericMethods.fnwait(2);
				DriverManager.getWebDriver().findElement(By.xpath("//img[@id='body_pageHeader_TransctionConfirm_btnConfirmImg']"))
						.click();
			}
			break;

		case "Payment Delete":
			WebElement details = DriverManager.getWebDriver().findElement(By.xpath("//a[@id='body_pageHeader_T1T']//span"));
			details.click();
			DriverManager.getWebDriver().switchTo().frame("frmPayment");
			DriverManager.getWebDriver().findElement(By.xpath("//img[@id='body_ParentGrid_ctl00_btnDeletePaymentImg']")).click();
			GenericMethods.fnwait(2);
			DriverManager.getWebDriver().findElement(By.xpath("//img[@id='body_appConfirm_btnConfirmImg']")).click();
			GenericMethods.fnwait(3);
			DriverManager.getWebDriver().switchTo().parentFrame();
			DriverManager.getWebDriver().findElement(By.xpath("//img[@id='body_pageHeader_btnCancelImg']")).click();
			break;
		}

		DriverManager.getWebDriver().switchTo().parentFrame();
		GenericMethods.fnwait(4);
	}

	public static String get_Voucher_Number() {
		GenericMethods.fnwait(2);
		String vochure = DriverManager.getWebDriver().findElement(By.xpath("//input[@id='body_txt_ReferenceNo_I']"))
				.getAttribute("value");
		return vochure;
	}

	public static void click_Close_Button() {
		WebElement btnClose = DriverManager.getWebDriver().findElement(By.xpath("//div[@id='body_btnClose_CD']"));
		btnClose.click();
		GenericMethods.fnwait(2);
	}

	public static void product_Line_Details(String LineItem, String strProductCode, String strQuantity,String strVarient) {

		WebElement dropProductCode = DriverManager.getWebDriver().findElement(By.xpath("//input[@id='body_lookup_ProductCode_I']"));
		WebElement txtQuantity = DriverManager.getWebDriver().findElement(By.xpath("//input[@id='body_txt_Quantity_I']"));
		WebElement txt_Varient=DriverManager.getWebDriver().findElement(By.xpath("//input[@id='body_lookup_VariantCode_I']"));
		
		switch (LineItem.trim()) {
		case "Product Code":
			GenericMethods.fn_Scroll_Web_Page(dropProductCode);
			GenericMethods.fn_ConditionalWaitForElement("web", dropProductCode, 7);
			GenericMethods.select_Drop_Down_Value(dropProductCode, strProductCode);
			break;

		case "Quantity":
			GenericMethods.fn_Scroll_Web_Page(txtQuantity);
			GenericMethods.fn_ConditionalWaitForElement("web", txtQuantity, 7);
			GenericMethods.fn_SetTextBoxValue(txtQuantity, strQuantity);
			break;
		case "Both":
			GenericMethods.fn_Scroll_Web_Page(dropProductCode);
			GenericMethods.fn_ConditionalWaitForElement("web", dropProductCode, 7);
			GenericMethods.select_Drop_Down_Value(dropProductCode, strProductCode);
			GenericMethods.fn_SetTextBoxValue(txtQuantity, strQuantity);
			break;
		case "Variant":
			GenericMethods.fn_Scroll_Web_Page(dropProductCode);
			GenericMethods.fn_ConditionalWaitForElement("web", dropProductCode, 7);
			GenericMethods.select_Drop_Down_Value(dropProductCode, strProductCode);
			GenericMethods.select_Drop_Down_Value(txt_Varient, strVarient);
			GenericMethods.fn_SetTextBoxValue(txtQuantity, strQuantity);
			break;
		}
	}

	public static void click_Save_Button(String SaveType) {
		WebElement btnSave = DriverManager.getWebDriver().findElement(By.xpath("//img[@id='body_btnSaveImg']"));
		WebElement btnSaveAndCreateNew = DriverManager.getWebDriver().findElement(By.xpath("//img[@id='body_btnSaveAndNewImg']"));
		switch (SaveType.trim()) {
		case "Save And New":
			btnSaveAndCreateNew.click();
			GenericMethods.fnwait(7);
			break;

		case "Save":
			btnSave.click();
			GenericMethods.fnwait(7);
			break;
		}
	}

	public static void click_Add_Grid_Button() {
		WebElement imgAdd = DriverManager.getWebDriver().findElement(By.xpath("//img[@id='body_btnAddToGridImg']"));
		GenericMethods.fnwait(2);
		GenericMethods.fn_Scroll_Web_Page(imgAdd);
		GenericMethods.fn_ConditionalWaitForElement("web", imgAdd, 10);
		GenericMethods.fn_WebElement_Highlight("web", imgAdd);
		imgAdd.click();
		GenericMethods.fnwait(3);
	}

	// added by Manju for sending values into currency field-27-04-2020
	/*public static void set_CurrencyFieldTextBoxValue(WebElement element, String strTextBoxCurrencyValue) {
		if (element.isDisplayed() && element.isEnabled()) {
			element.sendKeys(Keys.chord(Keys.CONTROL, "a"));
			fnwait(2);
			element.sendKeys(Keys.DELETE);
			fnwait(2);
			element.sendKeys(strTextBoxCurrencyValue);
		} else {
			//fnWriteSteps("Fail", element + " is not visible on UI");
			//TakeScreenshots.fn_take_Screenshot_Web(element + " is not visible");
		}
	}*/
	
	
	
	public static void set_CurrencyFieldTextBoxValue(WebElement element, String value) {
	    try {
	        if (element.isDisplayed() && element.isEnabled()) {
	            // Focus the element first
	            element.click();
	            fnwait(1);

	            // Select all text
	            element.sendKeys(Keys.chord(Keys.CONTROL, "a"));
	            fnwait(1);

	            // Delete existing text
	            element.sendKeys(Keys.DELETE);
	            fnwait(1);

	            // Enter the new value
	            element.sendKeys(value);
	            fnwait(1);

	            // Optional: press TAB to trigger any UI change events
	            element.sendKeys(Keys.TAB);
	        } else {
	            //fnWriteSteps("Fail", element + " is not visible on UI");
	            //TakeScreenshots.fn_take_Screenshot_Web(element + " is not visible");
	        }
	    } catch (Exception e) {
	        //BaseTest.getLogger(getClass()).error("Error while setting value: " + e.getMessage());
	        //TakeScreenshots.fn_take_Screenshot_Web("Exception in set_CurrencyFieldTextBoxValue");
	    }
	}

	//added by Manjuna add batch numbers in line item 
	 
	public static void add_Batch_Numbers(String  strBatchNo,String strManufacuringDate ) {
		GenericMethods.fnwait(10);
		DriverManager.getWebDriver().switchTo().frame("body_popupSerial_CIF-1");
		WebElement txt_BatchNumber=DriverManager.getWebDriver().findElement(By.xpath("//input[@id='body_txt_BatchNo_I']"));
		WebElement ManufacuringDate=DriverManager.getWebDriver().findElement(By.xpath("//input[@id='body_dt_ManufacturingDate_I']"));
		if(strBatchNo!=null) {
			//GenericMethods.fn_Scroll_Web_Page(txt_BatchNumber);
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_BatchNumber, 10);
			GenericMethods.fn_SetTextBoxValue(txt_BatchNumber, strBatchNo);
		}
		if(strManufacuringDate!=null) {
			//GenericMethods.fn_Scroll_Web_Page(ManufacuringDate);
			GenericMethods.fn_SetTextBoxValue(ManufacuringDate, strManufacuringDate);
		}
				
	}
	//added by Manjuna clicking on add button in batch number 
	public static void click_On_Batch_Number_Grid() {
		WebElement btn_GridAdd=DriverManager.getWebDriver().findElement(By.xpath("//img[@id='body_AddToGridImg']"));
		btn_GridAdd.click();
	}
	//added by Manjuna clicking on save  button in batch number 
	public static void click_On_Batch_Number_Save() {
		WebElement btn_Save=DriverManager.getWebDriver().findElement(By.xpath("//img[@id='body_btnSaveImg']"));
		btn_Save.click();
	}
	//added by Manjuna selecting  batch numbers in line item 
	public static void select_Batch_Number(String strQuantity) {
		DriverManager.getWebDriver().switchTo().frame("body_popupSerial_CIF-1");
		WebElement btn_SelectFromExisting=DriverManager.getWebDriver().findElement(By.xpath("//div[@id='body_btnSelectFromExisting_CD']"));
		WebElement btn_FinalSave=DriverManager.getWebDriver().findElement(By.xpath("//img[@id='body_btnSaveImg']"));
		GenericMethods.fn_ConditionalWaitForElement("Web", btn_SelectFromExisting, 10);
		btn_SelectFromExisting.click();
		GenericMethods.fnwait(10);
		WebElement txt_Quantity=DriverManager.getWebDriver().findElement(By.xpath("//input[@id='txtSelectedQuantity_1']"));
		WebElement btn_Save=DriverManager.getWebDriver().findElement(By.xpath("//img[@id='body_PopupSelectFromExisting_EditFinishImg']"));
		GenericMethods.fn_SetTextBoxValue(txt_Quantity, strQuantity);
		btn_Save.click();
		GenericMethods.fnwait(4);
		btn_FinalSave.click();
		DriverManager.getWebDriver().switchTo().parentFrame();
		
	}
	//added by manjuna for selecting existing serial number in line item 
	public static void select_Existing_SerialNumber() {
		DriverManager.getWebDriver().switchTo().frame("body_popupSerial_CIF-1");
		WebElement btn_SelectFromExisting=DriverManager.getWebDriver().findElement(By.xpath("//div[@id='body_btnSelectFromExisting_CD']"));
		WebElement btn_FinalSave=DriverManager.getWebDriver().findElement(By.xpath("//img[@id='body_btnSaveImg']"));
		GenericMethods.fn_ConditionalWaitForElement("Web", btn_SelectFromExisting, 10);
		btn_SelectFromExisting.click();
		WebElement chk_SelectSerialNumber=DriverManager.getWebDriver().findElement(By.xpath("//input[@id='chkSelect_1']"));
		WebElement btn_SaveNew=DriverManager.getWebDriver().findElement(By.xpath("//img[@id='body_PopupSelectFromExisting_EditFinishImg']"));
		GenericMethods.fnwait(2);
		chk_SelectSerialNumber.click();
		GenericMethods.fnwait(2);
		btn_SaveNew.click();
		GenericMethods.fnwait(4);
		btn_FinalSave.click();
		DriverManager.getWebDriver().switchTo().parentFrame();
	}
	//added by Manjuna for generate serial number in line item
	public static void generate_SerialNumber(String strNumber) {
		DriverManager.getWebDriver().switchTo().frame("body_popupSerial_CIF-1");
		WebElement strSerialNumber = DriverManager.getWebDriver().findElement(By.xpath("//input[@id='txtSerialNo_1']"));
		GenericMethods.fn_SetTextBoxValue(strSerialNumber, strNumber);
		DriverManager.getWebDriver().findElement(By.xpath("//img[@id='body_btnSaveImg']")).click();
		DriverManager.getWebDriver().switchTo().parentFrame();
	}
	
	
	//Created By Debasish on 10/03/2026
	public  void backOffice_SetDropdownBoxValue(WebElement element, String strdropdownValue) {
		fn_Scroll_Web_Page(element);
		if (element.isDisplayed()) {
			if (element.isEnabled()) {
				fn_WebElement_Highlight("Web", element);
				if (strdropdownValue != null) {
					
					clickCustom(element, strdropdownValue, TIMEOUT, DriverManager.getWebDriver());
					GenericMethods.fnwait(3);
					clearCustom(element, strdropdownValue, TIMEOUT, DriverManager.getWebDriver());
					
					GenericMethods.fnwait(5);
					sendKeys(element,strdropdownValue,strdropdownValue,TIMEOUT,DriverManager.getWebDriver());					
					GenericMethods.fnwait(4);
					//element.sendKeys(Keys.BACK_SPACE);
					GenericMethods.fnwait(4);
					element.sendKeys(Keys.ARROW_DOWN);
					GenericMethods.fnwait(4);
					element.sendKeys(Keys.RETURN);
					GenericMethods.fnwait(5);
				}
			} else {
				
			}
		} else {
			
		}
	}
	
	//Created By Debasish on 10/03/2026
	public static void fileUpload(String filepath) {
		Robot r;
		try {
			r = new Robot();
			StringSelection ss = new StringSelection(filepath);
			Toolkit.getDefaultToolkit().getSystemClipboard().setContents(ss, null);
			r.delay(5000);
			r.keyPress(KeyEvent.VK_CONTROL);
			r.keyPress(KeyEvent.VK_C);
			r.keyRelease(KeyEvent.VK_CONTROL);
			r.keyRelease(KeyEvent.VK_C);
			r.keyPress(KeyEvent.VK_CONTROL);
			r.keyPress(KeyEvent.VK_V);
			r.keyRelease(KeyEvent.VK_CONTROL);
			r.keyRelease(KeyEvent.VK_V);
			r.keyPress(KeyEvent.VK_ENTER);
			r.keyRelease(KeyEvent.VK_ENTER);
		} catch (AWTException e) {

			BaseTest.getErrorLogger().error("AWTException occured while creating RObot class object", e);
		}

	}
	
}
