package mobilePages.Transaction.DineIn;

import java.time.Duration;
import java.util.Arrays;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Pause;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class TableAvailabilityPage extends WebDriverUtility {
	String CLASS_NAME = Thread.currentThread().getStackTrace()[1].getClassName();

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/fbNegative")
	private WebElement RecallBtn;

	@AndroidFindBy(accessibility = "Navigate up")
	private WebElement backIocn;

	// 17-02-2026 PriyankaZ
	@AndroidFindBy(xpath = "//android.widget.TextView[contains(@text, 'FAMILY')]")
	private WebElement familySection;

	// 19-02-2026 Priyanka Z
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/fbNegative")
	private WebElement recallBtn;
	
	//23-02-2026 Priyanka Zingoni
	@AndroidFindBy(id="cloud.effiasoft.justbillingstd:id/fbPositive")
	private WebElement proceedBtnOnTableShift;

//24-02-2026
	@AndroidFindBy(id="cloud.effiasoft.justbillingstd:id/rightArrow")
	private WebElement rightArrow;

	//24-02-2026
		@AndroidFindBy(id="cloud.effiasoft.justbillingstd:id/leftArrow")
		private WebElement leftArrow;

	public TableAvailabilityPage() {
		PageFactory.initElements(new AppiumFieldDecorator(DriverManager.getMobileDriver()), this);
	}

	String TIMEOUT = new PropertyFileUtility().getPropertyFileData("timeout", IpathConstant.propertyFIlepath);

	public void selectTableBasedOnTableNo(String TableNo) {

		try {
			scrollToElementByText(TableNo, DriverManager.getMobileDriver());
			By productLocator = By.xpath("//android.widget.TextView[@text='" + TableNo + "']");
			// waitForElementVisibility(DriverManager.getMobileDriver().findElement(By.xpath("//android.widget.TextView[@text='"+productName+"']")),
			// timeout, DriverManager.getMobileDriver());
			waitForElementVisibility(DriverManager.getMobileDriver().findElement(productLocator), TIMEOUT,
					DriverManager.getMobileDriver());
			WebElement ele = DriverManager.getMobileDriver().findElement(productLocator);
			clickCustom(ele, "TableNo", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(TableAvailabilityPage.class).info(CLASS_NAME + "-" + "Table Selected  successfully");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to select Table '" + TableNo + "' from list", e);
			throw e;

		}
	}

	public void selectTableBasedOnTableNoAftertableStatusValidation(String TableNo, String tableStatus) {

		try {
			scrollToElementByText(TableNo, DriverManager.getMobileDriver());
			By productLocator = By.xpath("//android.widget.TextView[@text='" + TableNo + "']");
			waitForElementVisibility(DriverManager.getMobileDriver().findElement(productLocator), TIMEOUT,
					DriverManager.getMobileDriver());
			WebElement ele = DriverManager.getMobileDriver().findElement(productLocator);

			// table status validation
			By productLocator1 = By.xpath("//android.widget.TextView[@text='" + tableStatus + "']");
			waitForElementVisibility(DriverManager.getMobileDriver().findElement(productLocator1), TIMEOUT,
					DriverManager.getMobileDriver());
			WebElement ele1 = DriverManager.getMobileDriver().findElement(productLocator1);

			String productnameheadertext = getAttributeValue(ele1, DriverManager.getMobileDriver(), TIMEOUT, "text");
			Assert.assertNotSame(productnameheadertext, tableStatus);
			clickCustom(ele, "TableNo", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(TableAvailabilityPage.class).info(CLASS_NAME + "-" + "Table Selected  successfully");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to select Table '" + TableNo + "' from list", e);
			throw e;

		}
	}

	public void tableStatusValidation(String TableNo, String tableStatus) {
		try {
			scrollToElementByText(TableNo, DriverManager.getMobileDriver());

			// table status validation
			By productLocator = By.xpath("//android.widget.TextView[@text='" + tableStatus + "']");
			waitForElementVisibility(DriverManager.getMobileDriver().findElement(productLocator), TIMEOUT,
					DriverManager.getMobileDriver());
			WebElement ele = DriverManager.getMobileDriver().findElement(productLocator);

			String productnameheadertext = getAttributeValue(ele, DriverManager.getMobileDriver(), TIMEOUT, "text");
			Assert.assertEquals(productnameheadertext, tableStatus);

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to select Table '" + TableNo + "' from list", e);
			throw e;

		}
	}

	public void clickOnDineOrderRecallBtn() {
		try {
			clickCustom(RecallBtn, "RecallBtn", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(TableAvailabilityPage.class).info(CLASS_NAME + "-" + "RecallBtn clicked successfully");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click RecallBtn: " + e.getMessage(), e);
			throw e;
		}
	}

	public void clickOnTableAvailabilityBackIcon() {
		try {
			clickCustom(backIocn, "backIocn", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(TableAvailabilityPage.class).info(CLASS_NAME + "-" + "backIocn clicked successfully");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click backIocn: " + e.getMessage(), e);
			throw e;
		}
	}
	
	
//	
//	public void shiftOneTableOrderIntoOther(String occupiedTable,String availableTable,int duration) {
//		try {
//			 scrollToElementByText(occupiedTable, DriverManager.getMobileDriver());
//			
//				By productLocator = By.xpath("//android.widget.TextView[@text='" + occupiedTable + "']/parent::android.widget.LinearLayout");
//				waitForElementVisibility(DriverManager.getMobileDriver().findElement(productLocator), TIMEOUT,
//						DriverManager.getMobileDriver());
//				WebElement Sourceele = DriverManager.getMobileDriver().findElement(productLocator);
//				
//				 scrollToElementByText(availableTable, DriverManager.getMobileDriver());
//				//table status validation
//				By productLocator1 = By.xpath("//android.widget.TextView[@text='" + availableTable + "']/parent::android.widget.LinearLayout");
//				waitForElementVisibility(DriverManager.getMobileDriver().findElement(productLocator1), TIMEOUT,
//						DriverManager.getMobileDriver());
//				WebElement destele = DriverManager.getMobileDriver().findElement(productLocator1);
//				//longPressElement(DriverManager.getMobileDriver(), ele1, 0)
//				longPressAndDragAndDrop(DriverManager.getMobileDriver(), Sourceele, destele,duration);
//				BaseTest.getLogger(TableAvailabilityPage.class).info(CLASS_NAME + "-" +"Order shifted successfully");
//		} catch (Exception e) {
//			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to shift order: " + e.getMessage(),e);
//			throw e;
//		}
//	}
//
//	
	
	
	
	
//	
//	public void shiftOneTableOrderIntoOther(String occupiedTable,String availableTable,int duration) {
//		try {
//			 scrollToElementByText(occupiedTable, DriverManager.getMobileDriver());
//			
//				By productLocator = By.xpath("//android.widget.TextView[@text='" + occupiedTable + "']/parent::android.widget.LinearLayout");
//				waitForElementVisibility(DriverManager.getMobileDriver().findElement(productLocator), TIMEOUT,
//						DriverManager.getMobileDriver());
//				WebElement Sourceele = DriverManager.getMobileDriver().findElement(productLocator);
//				
//				 scrollToElementByText(availableTable, DriverManager.getMobileDriver());
//				//table status validation
//				By productLocator1 = By.xpath("//android.widget.TextView[@text='" + availableTable + "']/parent::android.widget.LinearLayout");
//				waitForElementVisibility(DriverManager.getMobileDriver().findElement(productLocator1), TIMEOUT,
//						DriverManager.getMobileDriver());
//				WebElement destele = DriverManager.getMobileDriver().findElement(productLocator1);
//				//longPressElement(DriverManager.getMobileDriver(), ele1, 0)
//				longPressAndDragAndDrop(DriverManager.getMobileDriver(), Sourceele, destele,duration);
//				BaseTest.getLogger(TableAvailabilityPage.class).info(CLASS_NAME + "-" +"Order shifted successfully");
//		} catch (Exception e) {
//			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to shift order: " + e.getMessage(),e);
//			throw e;
//		}
//	}
//
//	

	// 23-02-2026 Priyanka Z
	public void shiftOneTableOrderIntoOther(String occupiedTable, String availableTable, int holdDuration) {

		AndroidDriver driver = (AndroidDriver) DriverManager.getMobileDriver();

		try {

// Scroll to source
			scrollToElementByText(occupiedTable, driver);
			Thread.sleep(500);

			WebElement source = driver
					.findElement(By.xpath("//android.widget.TextView[@text='" + occupiedTable + "']"));

// Scroll to destination
			scrollToElementByText(availableTable, driver);
			Thread.sleep(500);

			WebElement destination = driver
					.findElement(By.xpath("//android.widget.TextView[@text='" + availableTable + "']"));

// Get center coordinates
			int startX = source.getLocation().getX() + source.getSize().getWidth() / 2;
			int startY = source.getLocation().getY() + source.getSize().getHeight() / 2;

			int endX = destination.getLocation().getX() + destination.getSize().getWidth() / 2;
			int endY = destination.getLocation().getY() + destination.getSize().getHeight() / 2;

// Perform drag using W3C
			PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
			Sequence sequence = new Sequence(finger, 1);

			sequence.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, startY));

			sequence.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));

			sequence.addAction(new Pause(finger, Duration.ofMillis(holdDuration)));

			sequence.addAction(
					finger.createPointerMove(Duration.ofMillis(1000), PointerInput.Origin.viewport(), endX, endY));

			sequence.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

			driver.perform(Arrays.asList(sequence));

			System.out.println("Order shifted successfully");

		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException("Drag and drop failed");
		}
	}
	

	// 17-2-2026--->Priyanka Z
	public void clickOnFamilySection() {
		try {
			clickCustom(familySection, "familySection", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(TableAvailabilityPage.class)
					.info(CLASS_NAME + "-" + "Family Section clicked successfully");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click Family Section: " + e.getMessage(), e);
			throw e;
		}
	}

	// 19-2-2026--->Priyanka Z
	public void clickOnRecallButton() {
		try {
			clickCustom(recallBtn, "Recall Button", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(TableAvailabilityPage.class)
					.info(CLASS_NAME + "-" + "FRecall Button clicked successfully");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click Recall Button: " + e.getMessage(), e);
			throw e;
		}

	}
		//23-2-2026--->Priyanka Z
				public void clickOnProceedBtnOnTableShift() {
					try {
						clickCustom(proceedBtnOnTableShift, "Proceed Button", TIMEOUT, DriverManager.getMobileDriver());
						BaseTest.getLogger(TableAvailabilityPage.class).info(CLASS_NAME + "-" + "Proceed Button clicked successfully");
						
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click Proceed Button: " + e.getMessage(),e);
						throw e;
					}
				}
				
				
				//24-2-2026--->Priyanka Z
				public void clickOnRightArrow() {
					try {
						clickCustom(rightArrow, "Right Arrow", TIMEOUT, DriverManager.getMobileDriver());
						BaseTest.getLogger(TableAvailabilityPage.class).info(CLASS_NAME + "-" + "Right Arrow clicked successfully");
						
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click Right Arrow: " + e.getMessage(),e);
						throw e;
					}
				
				}
				
				
				//24-2-2026--->Priyanka Z
				public void clickOnLeftArrow() {
					try {
						clickCustom(leftArrow, "Left Arrow", TIMEOUT, DriverManager.getMobileDriver());
						BaseTest.getLogger(TableAvailabilityPage.class).info(CLASS_NAME + "-" + "Left Arrow clicked successfully");
						
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click Left Arrow: " + e.getMessage(),e);
						throw e;
					}
				
				}
							
				
				
				
				
				
				
				
				
				
				
}
