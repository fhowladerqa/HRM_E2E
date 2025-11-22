package com.HRM.PageObjects;


import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.HRM.Base.BaseClass;
import com.HRM.actiondriver.ActionDriver;

 	

public class HRMEmployeeEditDetails extends BaseClass {
	
	 
	@FindBy(xpath = "//input[contains(@placeholder,'User')]")
	WebElement username;

	@FindBy(xpath = "//input[contains(@placeholder,'Pass')]")
	WebElement password;

	@FindBy(xpath = "//button[@type='submit']")
	WebElement submit_btn;

	@FindBy(xpath = "//span[contains(normalize-space(),'My Info')]")
	WebElement My_Info;

	@FindBy(xpath = "//h6[contains(normalize-space(),'Personal Details')]")
	WebElement CustDetails;
	
	@FindBy(xpath = "//input[@placeholder='First Name']")
	WebElement First_name;
	
	@FindBy(xpath = "//input[@placeholder='Middle Name']")
	WebElement Middle_Name;
	
	@FindBy(xpath = "//input[@placeholder='Last Name']")
	WebElement Last_Name;
	
	@FindBy(xpath = "/html[1]/body[1]/div[1]/div[1]/div[2]/div[2]/div[1]/div[1]/div[1]/div[2]/div[1]/form[1]/div[2]/div[1]/div[1]/div[1]/div[2]/input[1]")
	WebElement Emp_Id;
	
	@FindBy(xpath = "/html[1]/body[1]/div[1]/div[1]/div[2]/div[2]/div[1]/div[1]/div[1]/div[2]/div[1]/form[1]/div[2]/div[1]/div[2]/div[1]/div[2]/input[1]")
	WebElement other_id;
	
	@FindBy(xpath = "(//input[@class='oxd-input oxd-input--active'])[4]")
	WebElement Driver_License;
	
	@FindBy(xpath = "(//input[@placeholder='yyyy-dd-mm'])[1]")
	WebElement Lic_Exp_Dt;
	
	@FindBy(xpath = "/html[1]/body[1]/div[1]/div[1]/div[2]/div[2]/div[1]/div[1]/div[1]/div[2]/div[1]/form[1]/div[2]/div[2]/div[2]/div[1]/div[2]/div[1]/div[1]/input[1]")
	WebElement Exp_Date;
	
	@FindBy(xpath = "//label[normalize-space()='Male']")
	WebElement Gender;
			
	
	@FindBy(xpath = "//div[@class='orangehrm-horizontal-padding orangehrm-vertical-padding']//button[@type='submit'][normalize-space()='Save']") 
	WebElement Save_Btn;
	 
	public HRMEmployeeEditDetails() {

		PageFactory.initElements(getDriver(), this);
	}

	public void Existing_HRM_Emp(String uname, String pswd, String first_name, String middie_name, String last_name, String emp_id, String otherid, String driv_Lic, String exp_date) throws Throwable {
		ActionDriver action = new ActionDriver();
		action.type(username, uname);
		ActionDriver action2 = new ActionDriver();
		action2.type(password, pswd);
		ActionDriver action3 = new ActionDriver();
		action3.fluentWait(getDriver(), submit_btn, 5);
		ActionDriver action4 = new ActionDriver();
		action4.click(getDriver(), My_Info);
		ActionDriver action5 = new ActionDriver();
		action5.ImplicitWait(5000);
		ActionDriver action6 = new ActionDriver();
		action6.isDisplayed(getDriver(), CustDetails);
		
		ActionDriver action7 = new ActionDriver();
		action7.clearText_Input(getDriver(), First_name);
		Thread.sleep(2000);
		
		ActionDriver action8 = new ActionDriver();
		action8.TextTypewithExecutor(getDriver(), First_name, first_name);
		
		Thread.sleep(2000);
		
		ActionDriver action9 = new ActionDriver();
		action9.clearText_Input(getDriver(), Middle_Name);
		Thread.sleep(3000);
		ActionDriver action10 = new ActionDriver();
		//Action.type(Middle_Name, middie_name);
		action10.TextTypewithExecutor(getDriver(), Middle_Name, middie_name);
		
		Thread.sleep(2000);
		ActionDriver action11 = new ActionDriver();
		action11.clearText_Input(getDriver(), Last_Name);
		Thread.sleep(3000);
		ActionDriver action12 = new ActionDriver();
		//Action.type(Last_Name, last_name);
		action12.TextTypewithExecutor(getDriver(), Last_Name, last_name);
		ActionDriver action13 = new ActionDriver();
		//Action.findElement(getDriver(), Emp_Id);
		action13.clearText_Input(getDriver(), Emp_Id);
		Thread.sleep(3000);
		ActionDriver action14 = new ActionDriver();
		//Action.type(Emp_Id, emp_id);
		action14.TextTypewithExecutor(getDriver(), Emp_Id, emp_id);
		//Thread.sleep(3000);
		
		Thread.sleep(2000);
		ActionDriver action15 = new ActionDriver();
		action15.clearText_Input(getDriver(), other_id);
		Thread.sleep(3000);
		ActionDriver action16 = new ActionDriver();
		action16.TextTypewithExecutor(getDriver(), other_id, otherid);
		Thread.sleep(2000);
		ActionDriver action17 = new ActionDriver();
		//Action.type(other_id, otherid);
		action17.clearText_Input(getDriver(), Driver_License);
		Thread.sleep(2000);
		ActionDriver action18 = new ActionDriver();
		action18.TextTypewithExecutor(getDriver(), Driver_License, driv_Lic);
		Thread.sleep(2000); 
		ActionDriver action19 = new ActionDriver();
		action19.clearText_Input(getDriver(), Exp_Date);
		Thread.sleep(2000);
		ActionDriver action20 = new ActionDriver();
		action20.TextTypewithExecutor(getDriver(), Exp_Date, exp_date);
		Thread.sleep(2000);
		ActionDriver action21 = new ActionDriver();
		action21.click(getDriver(), Gender);
		Thread.sleep(4000);
		
		ActionDriver action22 = new ActionDriver();
		action22.fluentWait(getDriver(), Save_Btn, 5);
		Thread.sleep(4000);
		
	}

	
}
