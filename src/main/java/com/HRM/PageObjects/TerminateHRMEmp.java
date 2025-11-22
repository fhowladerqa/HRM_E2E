package com.HRM.PageObjects;

import org.openqa.selenium.WebElement;

import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.HRM.Base.BaseClass;
import com.HRM.actiondriver.ActionDriver;

public class TerminateHRMEmp extends BaseClass {
	
	@FindBy(xpath = "//input[@placeholder='Username']")
	WebElement username;

	@FindBy(xpath = "//input[@placeholder='Password']")
	WebElement password;

	@FindBy(xpath = "//button[@type='submit']")
	WebElement Submit;
	
	@FindBy(xpath = "//span[@class='oxd-text oxd-text--span oxd-main-menu-item--name'][normalize-space()='PIM']")
	WebElement PIM_Btn;
	
	@FindBy(xpath = "//a[normalize-space()='Employee List']")
	WebElement Employee_List;
	
	@FindBy(xpath = "/html[1]/body[1]/div[1]/div[1]/div[2]/div[2]/div[1]/div[2]/div[3]/div[1]/div[2]/div[1]/div[1]/div[9]/div[1]/button[1]/i[1]")
	WebElement Emp_Selection;

	@FindBy(xpath = "//h6[normalize-space()='Personal Details']")
	WebElement PersonalDetailsPage;
	
	@FindBy(xpath = "//a[normalize-space()='Job']")
	WebElement Job;

	@FindBy(xpath = "//h6[text()='Job Details']")
	WebElement Job_Details;
	
	@FindBy(xpath = "//button[normalize-space()='Terminate Employment']")
	WebElement Terminate_Btn;
	
	@FindBy(xpath = "(//input[@placeholder='yyyy-dd-mm'])[2]")
	WebElement Term_Date;
	
	@FindBy(xpath = "//div[@role='document']//form[@class='oxd-form']//div[@class='oxd-form-row']//div[@class='oxd-input-group oxd-input-field-bottom-space']//div//i[@class='oxd-icon bi-caret-down-fill oxd-select-text--arrow']")
	WebElement Arrow_1;
	
	@FindBy(xpath = "//span[normalize-space()='Resigned']")
	WebElement Term_Rea;
	
	@FindBy(xpath = "//textarea[@placeholder='Type here']")
	WebElement Note;
	
	@FindBy(xpath = "//body/div[@id='app']/div[@class='oxd-layout orangehrm-upgrade-layout']/div[@class='oxd-layout-container']/div[@class='oxd-layout-context']/div[@class='orangehrm-background-container']/div[@class='orangehrm-card-container']/div[@class='orangehrm-edit-employee']/div[@class='orangehrm-edit-employee-content']/div[@class='orangehrm-horizontal-padding orangehrm-vertical-padding']/div[@class='orangehrm-action-header']/h6[1]")
	WebElement Term_Disp;
	
	@FindBy(xpath = "//div[@role='document']//button[@type='submit'][normalize-space()='Save']")
	WebElement Save;
	
	@FindBy(xpath = "//button[normalize-space()='Activate Employment']")
	WebElement Act_Emp;
	
	public TerminateHRMEmp() {
		
		PageFactory.initElements(getDriver(), this);
	}
	
	public void LoginTermData(String uname, String pswd, String date, String Reason, String note) throws Exception {
		ActionDriver action = new ActionDriver();
		action.type(username, uname);
		action.type(password, pswd);
		action.click(getDriver(), Submit);
		action.ExplicitWait(getDriver(), PIM_Btn);
		action.click(getDriver(), PIM_Btn);
		Thread.sleep(3000);
		action.fluentWait(getDriver(), Employee_List, 5);
		action.click(getDriver(), Employee_List);
		
		//ActionDriver action6 = new ActionDriver();
		action.click(getDriver(), Emp_Selection);
		action.fluentWait(getDriver(), PersonalDetailsPage, 10);
		action.isDisplayed(getDriver(), PersonalDetailsPage);
		//action.fluentWait(getDriver(), Job, 10);
		action.ActionsClick(getDriver(), Job);
		//ActionDriver action9 = new ActionDriver();
		action.isDisplayed(getDriver(), Job_Details);
		//action.fluentWait(getDriver(), Terminate_Btn, 10);
		action.click(getDriver(), Terminate_Btn);
		//Thread.sleep(4000);
	    //ActionDriver action11 = new ActionDriver();
		action.type(Term_Date, date);
		
		action.click(getDriver(), Arrow_1);
		
		action.ActionsClick(getDriver(), Term_Rea);
		action.ExplicitWait(getDriver(), Note);
		action.type(Note, note);
		//Thread.sleep(3000);
		action.ExplicitWait(getDriver(), Save);
		action.JSClick(getDriver(), Save);
		action.isDisplayed(getDriver(), Term_Disp);
		action.ImplicitWait(5000);
		staticWait(5);
		action.click(getDriver(), Act_Emp);
	}
	
	
}
