package JBBackOffice.Retail;



import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import commonClass.GenericMethods;
import reusableComponents.DriverManager;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class BackOffice_Retail_MeasurementUnits extends WebDriverUtility {
	@FindBy(xpath="//div[@id='body_parentCallbackPanel_ParentGrid_btnAdd_CD']")
	WebElement btn_Add;
	@FindBy(xpath="//input[@id='body_parentCallbackPanel_ParentGrid_txt_CustomSearch_I']")
	WebElement txt_SearchBox;
	
	@FindBy(xpath="//div[@id='body_parentCallbackPanel_ParentGrid_refreshCallback_btnRefresh_CD']")
	WebElement btn_Refresh;
	@FindBy(xpath="//div[@id='body_parentCallbackPanel_ParentGrid_menuFilters_DXI0_T']")
	WebElement btn_Filters;
	@FindBy(xpath="//div[@id='body_parentCallbackPanel_ParentGrid_menuSettings_DXI0_T']")
	WebElement btn_MenuSettings;
	@FindBy(xpath="//div[@id='body_parentCallbackPanel_ParentGrid_menuExport_DXI0_T']")
	WebElement btn_menuExport;
	@FindBy(xpath="//div[@id='body_parentCallbackPanel_ParentGrid_menuUtilities_DXI0_T']")
	WebElement btn_menuUtilities;
	
	@FindBy(xpath="//span[@class='dx-vam dxm-contentText'][text()='Show All']")
	WebElement btn_ShowAll;
	//adding the unit
	@FindBy(xpath="//input[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_efnew_UnitCode_I']")
	WebElement txt_UnitCode;
	@FindBy(xpath="//input[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_efnew_Unit_I']")
	WebElement txt_Unit;
	@FindBy(xpath="//span[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_efnew_AllowFractionalQuantity_S_D']")
	WebElement check_AllowFractionalQuantity;
	@FindBy(xpath="//span[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_efnew_Active_S_D']")
	WebElement check_Active;
	@FindBy(xpath="//input[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_efnew_Factor_I']")
	WebElement txt_Factor;
	
	//Saving 
	@FindBy(xpath="//div[@class = 'dxb']//img[@title = 'SAVE']")
	WebElement btn_Save;
	@FindBy(xpath="//div[@class = 'dxb']//img[@title = 'Close']")
	WebElement btn_Close;

	//Edit mode Values
	@FindBy(css="#body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_ef0_UnitCode_0_I")
	WebElement edit_UnitCode;
	@FindBy(css="#body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_ef0_Unit_0_I")
	WebElement edit_Unit;
	@FindBy(css="#body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_ef0_Factor_0_I")
	WebElement edit_Factor;
	@FindBy(xpath="//span[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_ef0_AllowFractionalQuantity_0_S_D']")
	WebElement edit_AllowFractionalQuantity;
	@FindBy(xpath="//span[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_ef0_Active_0_S_D']")
	WebElement edit_IsActive;
	
	@FindBy(css = "#body_parentCallbackPanel_ParentGrid_appGrid_DXCBtn0")private WebElement Editiocn;
	
	public BackOffice_Retail_MeasurementUnits(){
		PageFactory.initElements(DriverManager.getWebDriver(), this);
	}
	String timeout=new PropertyFileUtility().getPropertyFileData("timeout", IpathConstant.propertyFIlepath);

	
	public void fn_Click_Add_Button() {
		if(btn_Add.isDisplayed() && btn_Add.isEnabled()){
			GenericMethods.fn_ConditionalWaitForElement("Web", btn_Add, 10);
			btn_Add.click();
			//fnWriteSteps("Pass", "Add button is Working");
		}else{
			//fnWriteSteps("Fail", "Add button is not Working");
		}
	}
	
	public void fn_clearSearchBOX() {
					
    clearCustom(txt_SearchBox, "clear serachbox",timeout, DriverManager.getWebDriver());		
		}
	
	
	
    public void fn_Click_Close_Button() {
		if(btn_Close.isDisplayed() && btn_Close.isEnabled()){
			GenericMethods.fn_ConditionalWaitForElement("Web", btn_Close, 10);
			btn_Close.click();
			//fnWriteSteps("Pass", "Close button is Working");
		}else{
			//fnWriteSteps("Fail", "Close button is not Working");
		}
	}
	
    public void fn_Click_Save_Button(){
    	if(btn_Save.isDisplayed() && btn_Save.isEnabled()){
    		GenericMethods.fnwait(4);
    		System.out.println("Cliking on save Button");
    		GenericMethods.fnwait(2);
    		//GenericMethods.fn_WebElement_Highlight("Web", btn_Save);
			GenericMethods.fn_ConditionalWaitForElement("Web", btn_Save, 10);
			btn_Save.click();
			System.out.println("Save Button is Working");
			//fnWriteSteps("Pass", "Save button is Working");
		}else{
			//fnWriteSteps("Fail", "Save button is not Working");
		}
    }
    public void fn_Check_Element_Enable_And_Displayed(){
	
    	if (btn_Add.isEnabled()&& btn_Add.isDisplayed()) {
			//fnWriteSteps("Pass", "Add Button is Enabled or Displayed ");
		} else {
			//fnWriteSteps("Fail", "Add Button is Not Enabled or Displayed");
		}
		if (txt_SearchBox.isEnabled()&& txt_SearchBox.isDisplayed()) {
			//fnWriteSteps("Pass", "Search Box is Enabled or Displayed");
		} else {
			//fnWriteSteps("Pass", "Search Box is Not Enabled or Displayed");
		}
		if (btn_Refresh.isEnabled()&& btn_Refresh.isDisplayed()) {
			//fnWriteSteps("Pass", "Refresh Button is Enabled or Displayed");
		} else {
			//fnWriteSteps("Fail", "Refresh Button is Not Enabled or Displayed");
		}
		if (btn_MenuSettings.isEnabled()&& btn_MenuSettings.isDisplayed()) {
			//fnWriteSteps("Pass", "Settings Button is Enabled and Displayed");
		} else {
			//fnWriteSteps("Fail", "Settings Button is Not Enabled and Displayed");
		}
		if (btn_menuExport.isEnabled()&& btn_menuExport.isDisplayed()) {
			//fnWriteSteps("Pass", "Export Button is Enabled or Displayed");
		} else {
			//fnWriteSteps("Fail", "Export Button Not is Enabled or Displayed");
		}
		if (btn_menuUtilities.isEnabled()&& btn_menuUtilities.isDisplayed()) {
			//fnWriteSteps("Pass", "Menu Utilities is Enabled and Displayed");
		} else {
			//fnWriteSteps("Fail", "Menu Utilities is Not Enabled and Displayed");
		}
		if (btn_Filters.isEnabled()&& btn_Filters.isDisplayed()) {
			//fnWriteSteps("Pass", "Filters is Enabled or Displayed");
		} else {
			//fnWriteSteps("Fail", "Filters is Not Enabled or Displayed");
		}
		
	}

    public boolean fn_Check_Record_Saved_Or_Not(String strUnitCode){
    	boolean ActualResult = false;
    	System.out.println(strUnitCode);
    	GenericMethods.fn_ConditionalWaitForElement("Web", btn_Filters, 10);
    	GenericMethods.fnwait(3);
    	btn_Filters.click();
    	GenericMethods.fn_ConditionalWaitForElement("Web", btn_ShowAll, 10);
    	btn_ShowAll.click();
    	GenericMethods.fnwait(3);
    	GenericMethods.fn_ConditionalWaitForElement("Web", txt_SearchBox, 10);
    	GenericMethods.fn_SetTextBoxValue(txt_SearchBox, strUnitCode);
    	GenericMethods.fnwait(10);
    	System.out.println("Finding the Web Element for Table");
    	List<WebElement> tableRow =DriverManager.getWebDriver().findElements(By.xpath("//table[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXMainTable']//tbody//tr//td[2]"));
    	GenericMethods.fnwait(10);
    	for (int i = 0; i < tableRow.size(); i++) {
    		if (tableRow.get(i).getText().trim().equals(strUnitCode.trim())) {
    		    ActualResult = true;
    		    break;
    		} else {
    		    ActualResult = false;
    		}
    	}
    		
   		
	return ActualResult;
    	
    }
    
    
    public boolean fn_Delete_Record(String strUnitCode){
    	boolean ActualResult = false;
    	GenericMethods.fnwait(5);
    	btn_Filters.click();
    	GenericMethods.fnwait(5);
    	btn_ShowAll.click();
    	GenericMethods.fnwait(5);
    	GenericMethods.fn_SetTextBoxValue(txt_SearchBox, strUnitCode);
    	GenericMethods.fnwait(10);
    	System.out.println("Finding the Web Element for Table");
    	List<WebElement> tableRow =DriverManager.getWebDriver().findElements(By.xpath("//table[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXMainTable']//tbody//tr//td[1]"));
    	GenericMethods.fnwait(10);
    	for (int i = 1; i < tableRow.size(); i++) {
    		if (tableRow.get(i).getText().trim().equals((strUnitCode).trim())) {
    			System.out.println(i);
    			DriverManager.getWebDriver().findElement(
						By.xpath("//table[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXMainTable']//tbody//tr["
								+ (i + 1) + "]//td[5]//a[2]")).click();
				GenericMethods.fnwait(4);
				DriverManager.getWebDriver().findElement(By.xpath("//div[@id='body_parentCallbackPanel_ParentGrid_btnConfirm_CD']")).click();
				ActualResult = true;
				
					break;
			} 
		}
		return ActualResult;
	}
    public boolean fn_Check_EditRecord(String strUnitCode){
    	boolean ActualResult = false;
    	GenericMethods.fnwait(5);
    	btn_Filters.click();
    	GenericMethods.fnwait(5);
    	btn_ShowAll.click();
    	GenericMethods.fnwait(5);
    	GenericMethods.fn_SetTextBoxValue(txt_SearchBox, strUnitCode);
    	GenericMethods.fnwait(10);
    	System.out.println("Finding the Web Element for Table");
    	List<WebElement> tableRow =DriverManager.getWebDriver().findElements(By.xpath("//table[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXMainTable']//tbody//tr//td[2]"));
    	GenericMethods.fnwait(10);  
    	for (int i = 1; i < tableRow.size(); i++) {
    		if (tableRow.get(i).getText().trim().equals((strUnitCode).trim())) {
    			Actions Web_Action = new Actions(DriverManager.getWebDriver()).doubleClick(tableRow.get(i));
				Web_Action.build().perform();
				ActualResult = true;
				if (ActualResult = true)
					break;
			} else {
				ActualResult = false;
			}
		}
		return ActualResult;
    	
    }
    
    
    
    public boolean fn_Check_EditRecord1(String strUnitCode){
    	boolean ActualResult = false;
    	GenericMethods.fnwait(5);
    	btn_Filters.click();
    	GenericMethods.fnwait(5);
    	btn_ShowAll.click();
    	GenericMethods.fnwait(5);
    	GenericMethods.fn_SetTextBoxValue(txt_SearchBox, strUnitCode);
    	GenericMethods.fnwait(10);
    	System.out.println("Finding the Web Element for Table");
    	//Editiocn
    	//GenericMethods.fn_ConditionalWaitForElement("web", Editiocn, 20);
    	GenericMethods.fnwait(4);
    	Editiocn.click();
    	ActualResult = true;
    	return ActualResult;
    	
    }
    
    
    public boolean fn_Check_Mandatory_Field_Validation(String strUnitCode,String strUnit ,String strFactor){
    	boolean Webelement = false;
    	fn_Click_Add_Button();
    	GenericMethods.fnwait(4);
    	if (txt_UnitCode.isDisplayed() && txt_UnitCode.isEnabled()) {
			System.out.println("Unit code is displyed or Enabled");
			System.out.println(strUnitCode);
			GenericMethods.fnwait(3);
			GenericMethods.fn_SetTextBoxValue(txt_UnitCode, strUnitCode);
			//fnWriteSteps("Pass", "Unit codeis displyed or Enabled");
			Webelement = true;
		} else {
			Webelement = false;
			System.out.println("Unit code is not displyed or Enabled");
			//fnWriteSteps("Fail", "Unit code is not displyed or Enabled");
		}
    	if(txt_Unit.isDisplayed()&& txt_Unit.isEnabled()){
    		System.out.println("Unit is displyed or Enabled");
			GenericMethods.fnwait(3);
			GenericMethods.fn_SetTextBoxValue(txt_Unit, strUnit);
			//fnWriteSteps("Pass", "Unit is displyed or Enabled");
			Webelement = true;
    	}else{
    		Webelement = false;
			System.out.println("Unit is not displyed or Enabled");
			//fnWriteSteps("Fail", "Unit is not displyed or Enabled");
    	}
    	if(txt_Factor.isDisplayed() && txt_Factor.isEnabled()){
    		System.out.println("Factor is displyed or Enabled");
			GenericMethods.fnwait(3);
			GenericMethods.fn_SetTextBoxValue(txt_Factor, strFactor);
			//fnWriteSteps("Pass", "Unit is displyed or Enabled");
			Webelement = true;
    	}else{
    		Webelement = false;
			System.out.println("Unit is not displyed or Enabled");
			//fnWriteSteps("Fail", "Unit is not displyed or Enabled");
    	}
    	fn_Click_Save_Button();
    //	fn_Click_Close_Button();
		return Webelement;
    }

    public void fn_EnterValues(String strUnitCode,String strUnit,String strFactor,String strAllowFractionalQuantity,String strIsActive){
    	if(strUnitCode!=null){
    		System.out.println("Enetering Unit code values");
    		GenericMethods.fnwait(4);
    		GenericMethods.fn_SetTextBoxValue(txt_UnitCode, strUnitCode);
    		System.out.println("Unit code value is Enetered");
    	}if(strUnit!=null){
    		System.out.println("Enetering Unit value");
    		GenericMethods.fnwait(4);
    		GenericMethods.fn_SetTextBoxValue(txt_Unit, strUnit);
    		System.out.println("Unit value is Enetered");
    	}if(strFactor!=null){
    		System.out.println("Enetering Factor value");
    		GenericMethods.fnwait(4);
    		GenericMethods.fn_SetTextBoxValue(txt_Factor, strFactor);
    		System.out.println("Factor value is Enetered");
    	}if(strAllowFractionalQuantity!=null){
    		System.out.println("Enetering AllowFractionalQuantity value");
    		GenericMethods.fnwait(4);
    		GenericMethods.fn_Check_CheckBox(check_AllowFractionalQuantity, strAllowFractionalQuantity);
    		System.out.println("AllowFractionalQuantity value is Enetered");
    	}if(strIsActive!=null){
    		System.out.println("Enetering IsActive value");
    		GenericMethods.fnwait(4);
    		GenericMethods.fn_Check_CheckBox(check_Active, strIsActive);
    		System.out.println("IsActive value is Enetered");
    	}
    }
    public void fn_EnterValues_InEdit(String strUnitCode,String strUnit,String strFactor,String strAllowFractionalQuantity,String strIsActive){
    	if(strUnitCode!=null){
    		System.out.println("Enetering Unit code values");
    		GenericMethods.fnwait(4);
    		GenericMethods.fn_SetTextBoxValue(edit_UnitCode, strUnitCode);
    		System.out.println("Unit code value is Enetered");
    	}if(strUnit!=null){
    		System.out.println("Enetering Unit value");
    		GenericMethods.fnwait(4);
    		GenericMethods.fn_SetTextBoxValue(edit_Unit, strUnit);
    		System.out.println("Unit value is Enetered");
    	}if(strFactor!=null){
    		System.out.println("Enetering Factor value");
    		GenericMethods.fnwait(4);
    		GenericMethods.fn_SetTextBoxValue(edit_Factor, strFactor);
    		System.out.println("Factor value is Enetered");
    	}if(strAllowFractionalQuantity!=null){
    		System.out.println("Enetering AllowFractionalQuantity value");
    		GenericMethods.fnwait(4);
    		GenericMethods.fn_Check_CheckBox(edit_AllowFractionalQuantity, strAllowFractionalQuantity);
    		System.out.println("AllowFractionalQuantity value is Enetered");
    	}if(strIsActive!=null){
    		System.out.println("Enetering IsActive value");
    		GenericMethods.fnwait(4);
    		GenericMethods.fn_Check_CheckBox(edit_IsActive, strIsActive);
    		System.out.println("IsActive value is Enetered");
    	}
    }
    public boolean fn_TryTo_Modifly_UnitCode(String strUnitCode){
    	boolean Webelement = false;
    	if (edit_UnitCode.isDisplayed() && edit_UnitCode.isEnabled()) {
			System.out.println("Unit code is displyed or Enabled");
			GenericMethods.fnwait(3);
			GenericMethods.fn_SetTextBoxValue(edit_UnitCode, strUnitCode);
			//fnWriteSteps("Pass", "Unit codeis displyed or Enabled");
			Webelement = true;
		} else {
			Webelement = false;
			System.out.println("Unit code is not displyed or Enabled");
			//fnWriteSteps("Fail", "Unit code is not displyed or Enabled");
		}
    	fn_Click_Close_Button();
    	return Webelement;
    }
    
}
