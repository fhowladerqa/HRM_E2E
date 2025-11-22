package com.HRM.PageObjects;

import java.util.Date;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.net.UrlChecker.TimeoutException;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.HRM.Base.BaseClass;
import com.HRM.actiondriver.ActionDriver;

public class HRMAddNewUser extends BaseClass {

	@FindBy(xpath = "//input[@placeholder='Username']")
	WebElement username;

	@FindBy(xpath = "//input[@placeholder='Password']")
	WebElement password;

	@FindBy(xpath = "//button[@type='submit']")
	WebElement submit_btn;

	@FindBy(xpath = "//span[text()='PIM']")
	WebElement PIM;

	@FindBy(xpath = "//*[text()=' Add ']")
	WebElement Add_Emp;

	@FindBy(xpath = "//h6[normalize-space()='Add Employee']")
	WebElement Ver_New_Emp;

	@FindBy(xpath = "//input[@name='firstName']")
	WebElement First_Name;

	@FindBy(xpath = "//input[@name='middleName']")
	WebElement Middle_Name;

	@FindBy(xpath = "//input[@placeholder='Last Name']")
	WebElement Last_Name;

	@FindBy(xpath = "/html[1]/body[1]/div[1]/div[1]/div[2]/div[2]/div[1]/div[1]/form[1]/div[1]/div[2]/div[1]/div[2]/div[1]/div[1]/div[2]/input[1]")
	WebElement Emp_Id;
	
	@FindBy(xpath = "//input[@type='checkbox']")
	WebElement Log_Create;

	@FindBy(xpath = "(//input[@class='oxd-input oxd-input--active'])[3]")
	WebElement New_Username;

	@FindBy(xpath = "(//input[@type='password'])[1]")
	WebElement New_Password;

	@FindBy(xpath = "(//input[@type='password'])[2]")
	WebElement Confirm_password;

	@FindBy(xpath = "//button[normalize-space()='Save']")
	WebElement Save;

	@FindBy(xpath = "//h6[normalize-space()='Personal Details']")
	WebElement NewCust_Details;
	
	@FindBy(xpath = "//span[normalize-space()='Admin']")
	WebElement Admin;
	
	/*
	 * @FindBy(xpath = "//div[contains(text(),'JBerry')]") WebElement NewCustAdded;
	 */
	
	@FindBy(xpath = "//div[contains(text(),'emp_id')]")
	WebElement NewCustAdded;

	@FindBy(xpath = "//i[@class='oxd-icon bi-caret-down-fill oxd-userdropdown-icon']")
	WebElement Icon_btn;

	@FindBy(xpath = "//a[normalize-space()='Logout']")
	WebElement Logout_btn;

	public HRMAddNewUser() {

		PageFactory.initElements(getDriver(), this);
	}

	public void New_EmployeeHRM(String uname, String pswd, String first_name, String middle_name, String last_name, String emp_id, String uid, String pw, String conf_pw) throws Throwable {
		ActionDriver action = new ActionDriver();
		action.type(username, uname);
		ActionDriver action2 = new ActionDriver();
		action2.type(password, pswd);
		ActionDriver action3 = new ActionDriver();
		action3.fluentWait(getDriver(), submit_btn, 5);
		ActionDriver action4 = new ActionDriver();
		//Action.click(getDriver(), submit_btn);
		//Action.ExplicitWait(submit_btn, 4000);
		action4.click(getDriver(), PIM);
		ActionDriver action5 = new ActionDriver();
		action5.click(getDriver(), Add_Emp);
		ActionDriver action6 = new ActionDriver();
		action6.ImplicitWait(4000);
		ActionDriver action7 = new ActionDriver();
		action7.isDisplayed(getDriver(), Ver_New_Emp);
		ActionDriver action8 = new ActionDriver();
		action8.type(First_Name, first_name);
		ActionDriver action9 = new ActionDriver();
		action9.TextTypewithExecutor(getDriver(), Middle_Name, middle_name);
		//Action.ExplicitWait(Add_Emp, 4000);
		Thread.sleep(7000);
		ActionDriver action10 = new ActionDriver();
		action10.TextTypewithExecutor(getDriver(), Last_Name, last_name);
		Thread.sleep(3000);
		ActionDriver action11 = new ActionDriver();
		action11.type(Emp_Id, emp_id);
		
		ActionDriver action12 = new ActionDriver();
		action12.click(getDriver(), Log_Create);
		ActionDriver action13 = new ActionDriver();
		//Action.ExplicitWait(Add_Emp, 4000);
		action13.type(New_Username, getUID());
		ActionDriver action14 = new ActionDriver();
		action14.type(New_Password, pw);
		ActionDriver action15 = new ActionDriver();
		action15.type(Confirm_password, conf_pw);
		ActionDriver action16 = new ActionDriver();
		action16.click(getDriver(), Save);
		ActionDriver action17 = new ActionDriver();
		//Action.ExplicitWait(Add_Emp, 4000);
		action17.selectBySendKeysRobot(getDriver(), Last_Name, last_name);
		ActionDriver action18 = new ActionDriver();
		action18.JSClick(getDriver(), Save);
		
	}


	
	public boolean New_Details() throws Exception, TimeoutException {
		ActionDriver action = new ActionDriver();
		action.ImplicitWait(10000);
		ActionDriver action2 = new ActionDriver();
		return action2.isDisplayed(getDriver(), NewCust_Details);
		   
	    
	}
	
	public boolean verifyNewCustAdded() throws TimeoutException {
		
		ActionDriver action = new ActionDriver();
		action.fluentWait(getDriver(), Admin, 5);
		
		
		ActionDriver action2 = new ActionDriver();
		return action2.isDisplayed(getDriver(), NewCustAdded);
		
		 
	}
	
	public String getUID() {
		
		Date date = new Date();
		return "emp_id"+date.toString().replace("/", ":");
	}
	public void Logout () throws TimeoutException {
		ActionDriver action = new ActionDriver();
		action.click(getDriver(), Icon_btn);
		ActionDriver action2 = new ActionDriver();
		action2.click(getDriver(), Logout_btn);
	}

}
