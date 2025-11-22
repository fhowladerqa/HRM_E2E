package com.HRM.PageObjects;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.net.UrlChecker.TimeoutException;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.HRM.Base.BaseClass;
import com.HRM.actiondriver.ActionDriver;


public class HRMExistingEmployeeDetails extends BaseClass {
	
	
	
	@FindBy(xpath = "//input[@placeholder='Username']")
	WebElement username;

	@FindBy(xpath = "//input[@placeholder='Password']")
	WebElement password;

	@FindBy(xpath = "//button[@type='submit']")
	WebElement submit_btn;
	
	@FindBy(xpath = "//span[text()='PIM']")
	WebElement PIM;

	@FindBy(xpath = "/html[1]/body[1]/div[1]/div[1]/div[2]/div[2]/div[1]/div[1]/div[2]/form[1]/div[1]/div[1]/div[1]/div[1]/div[2]/div[1]/div[1]/input[1]")
	WebElement emp_name;
	
	@FindBy(xpath = "/html[1]/body[1]/div[1]/div[1]/div[2]/div[2]/div[1]/div[1]/div[2]/form[1]/div[1]/div[1]/div[2]/div[1]/div[2]/input[1]")
	WebElement Emp_ID;
	
	@FindBy(xpath = "//div[3]//div[1]//div[2]//div[1]//div[1]//div[2]//i[1]")
	WebElement Arrow_1;
	
	@FindBy(xpath = "//span[contains(text(),'Full-Time Contract')]")
	WebElement Status;
	
	@FindBy(xpath = "//div[4]//div[1]//div[2]//div[1]//div[1]//div[2]//i[1]")
	WebElement Text_Arrow2;
	
	@FindBy(xpath = "//span[normalize-space()='Current Employees Only']")
	WebElement Curr_Emp;
	
	@FindBy(xpath = "/html[1]/body[1]/div[1]/div[1]/div[2]/div[2]/div[1]/div[1]/div[2]/form[1]/div[1]/div[1]/div[5]/div[1]/div[2]/div[1]/div[1]/input[1]")
	WebElement Supervisor;
	
	@FindBy(xpath = "/html[1]/body[1]/div[1]/div[1]/div[2]/div[2]/div[1]/div[1]/div[2]/form[1]/div[1]/div[1]/div[6]/div[1]/div[2]/div[1]/div[1]/div[2]/i[1]")
	WebElement Text_Arrow3;

	@FindBy(xpath = "//span[normalize-space()='QA Engineer']")
	WebElement Acct_assis;
	
	@FindBy(xpath = "/html[1]/body[1]/div[1]/div[1]/div[2]/div[2]/div[1]/div[1]/div[2]/form[1]/div[1]/div[1]/div[7]/div[1]/div[2]/div[1]/div[1]/div[2]/i[1]")
	WebElement Text_Arrow4;
	
	@FindBy(xpath = "//span[normalize-space()='Quality Assurance']")
	WebElement Adminis;
	
	@FindBy(xpath = "//button[text()=' Search ']")
	WebElement Search_btn;

	@FindBy(xpath = "(//button[@type='button'])[6]")
	WebElement Fill_Edit;
	
	@FindBy(xpath = "//h6[normalize-space()='Personal Details']")
	WebElement Details_Disp;
	
	@FindBy(xpath = "//a[normalize-space()='Contact Details']")
	WebElement Cont_Det;
	
	@FindBy(xpath = "//h6[contains(normalize-space(),'Contact')]")
	WebElement Cont_Det_Disp;
	
	@FindBy(xpath = "//a[normalize-space()='Emergency Contacts']")
	WebElement Emergen_Cont;
	
	@FindBy(xpath = "//h6[contains(normalize-space(),'Assigned')]")
	WebElement Disp_Emergen;
	
	@FindBy(xpath = "//a[normalize-space()='Dependents']")
	WebElement Dependents;
	
	@FindBy(xpath = "//h6[text()='Assigned Dependents']")
	WebElement Disp_Depen;
	
	@FindBy(xpath = "//a[normalize-space()='Immigration']")
	WebElement Immigration;
	
	@FindBy(xpath = "//h6[normalize-space()='Assigned Immigration Records']")
	WebElement Disp_Immigration;
	
	@FindBy(xpath = "/html[1]/body[1]/div[1]/div[1]/div[2]/div[2]/div[1]/div[1]/div[1]/div[1]/div[2]/div[6]/a[1]")
	WebElement Job;
	
	@FindBy(xpath = "//h6[normalize-space()='Job Details']")
	WebElement Disp_Job;
	
	@FindBy(xpath = "//a[normalize-space()='Salary']")
	WebElement Salary;
	
	@FindBy(xpath = "//h6[contains(normalize-space(),'Assigned Salary')]")
	WebElement Ver_Salary;
	
	@FindBy(xpath = "//a[normalize-space()='Report-to']")
	WebElement Report_To;
	
	@FindBy(xpath = "//h6[normalize-space()='Report to']")
	WebElement Disp_Report;
	
	@FindBy(xpath = "//a[normalize-space()='Qualifications']")
	WebElement Quali;
	
	@FindBy(xpath = "//h6[normalize-space()='Qualifications']")
	WebElement Disp_Quali;
	
	@FindBy(xpath = "//a[normalize-space()='Memberships']")
	WebElement Memberships;
	
	@FindBy(xpath ="//h6[normalize-space()='Assigned Memberships']")
	WebElement Disp_Member;
	
	@FindBy(xpath = "//i[@class='oxd-icon bi-caret-down-fill oxd-userdropdown-icon']")
	WebElement Icon_btn;

	@FindBy(xpath = "//a[normalize-space()='Logout']")
	WebElement Logout_btn;

	public HRMExistingEmployeeDetails() {

		PageFactory.initElements(getDriver(), this);
	}

	public void EnterExistingCust(String uname, String pswd, String employee, String emp_id, String emp_status, String sup_name, String job_title, String sub_unit) throws Throwable {
		
		ActionDriver action = new ActionDriver();
		action.type(username, uname);
		action.type(password, pswd);
		action.click(getDriver(), submit_btn);
		try {
			//ActionDriver action1 = new ActionDriver();
			action.fluentWait(getDriver(),  PIM, 5);
			action.JSClick(getDriver(), PIM);
		} catch (Throwable e) {
		 //Thread.sleep(5000);
			e.printStackTrace();
		}
		ActionDriver action3 = new ActionDriver();
		action3.type(emp_name, employee);
		ActionDriver action4 = new ActionDriver();
		action4.type(Emp_ID, emp_id);
		ActionDriver action5 = new ActionDriver();
		action5.click(getDriver(), Arrow_1);
		Thread.sleep(5000);
		ActionDriver action6 = new ActionDriver();
		action6.click(getDriver(), Status);
		Thread.sleep(4000);
		ActionDriver action7 = new ActionDriver();
		action7.click(getDriver(), Text_Arrow2);
		ActionDriver action8 = new ActionDriver();
		action8.click(getDriver(), Curr_Emp);
		Thread.sleep(2000);
		ActionDriver action9 = new ActionDriver();
		//Action.type(Supervisor, sup_name);
		action9.click(getDriver(), Text_Arrow3);
		Thread.sleep(2000);
		ActionDriver action10 = new ActionDriver();
		action10.click(getDriver(), Acct_assis);
		Thread.sleep(3000);
		ActionDriver action11 = new ActionDriver();
		action11.click(getDriver(), Text_Arrow4);
		ActionDriver action12 = new ActionDriver();
		action12.click(getDriver(), Adminis);
		Thread.sleep(3000);
		ActionDriver action13 = new ActionDriver();
		action13.click(getDriver(), Search_btn);
		Thread.sleep(3000);
		
		
	}
	
	public void Details() throws Exception {
		
		ActionDriver action = new ActionDriver();
		action.ImplicitWait(5000);
		ActionDriver action2 = new ActionDriver();
		action2.click(getDriver(), Fill_Edit);
		ActionDriver action3 = new ActionDriver();
		action3.isDisplayed(getDriver(), Details_Disp);
		
	}
	
	public void Cont_Det() throws InterruptedException, TimeoutException {
		ActionDriver action = new ActionDriver();
		action.click(getDriver(), Cont_Det);
		Thread.sleep(2000);
		ActionDriver action2 = new ActionDriver();
		action2.isDisplayed(getDriver(), Cont_Det_Disp);
		
	}
		
	public void Dependents() throws InterruptedException, TimeoutException {
	ActionDriver action = new ActionDriver();
	action.click(getDriver(), Dependents);
		Thread.sleep(2000);
		ActionDriver action2 = new ActionDriver();
		action2.isDisplayed(getDriver(), Disp_Depen);
		
	}
	
	public void Immigration() throws InterruptedException, TimeoutException {
		ActionDriver action = new ActionDriver();
		action.ExplicitWait(getDriver(), Immigration);
		action.click(getDriver(), Immigration);
		action.fluentWait(getDriver(), Disp_Immigration, 5);
		action.isDisplayed(getDriver(), Disp_Immigration);
	}
		
	public void job() throws InterruptedException, TimeoutException {
		try {
			ActionDriver action = new ActionDriver();
			action.ImplicitWait(3000);
			//ActionDriver action2 = new ActionDriver();
			action.JSClick(getDriver(), Job);
		} catch (Throwable e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		//Thread.sleep(1000);
		ActionDriver action = new ActionDriver();
		action.isDisplayed(getDriver(), Disp_Job);
	}
	
	public void Salary() throws Throwable {
		
			ActionDriver action = new ActionDriver();
			action.JSClick(getDriver(), Salary);
			Thread.sleep(2000);
		ActionDriver action2 = new ActionDriver();
		action2.isDisplayed(getDriver(), Ver_Salary);
	}
		
	public void Report() throws InterruptedException, TimeoutException {
	ActionDriver action = new ActionDriver();
	action.ExplicitWait(getDriver(), Report_To);
	action.click(getDriver(), Report_To);
		action.fluentWait(getDriver(), Disp_Report, 10);
		action.isDisplayed(getDriver(), Disp_Report);
		
	}
		
	public void Qualification() throws InterruptedException, TimeoutException {
		ActionDriver action = new ActionDriver();
		action.fluentWait(getDriver(),Quali, 10);
		action.click(getDriver(), Quali);
			
			//ActionDriver action2 = new ActionDriver();
			action.isDisplayed(getDriver(), Disp_Quali);
	}
		
	public void Memeberships() throws InterruptedException, Exception {
	ActionDriver action = new ActionDriver();
	action.fluentWait(getDriver(),Memberships, 10);
	action.click(getDriver(), Memberships);
		
		action.ExplicitWait(getDriver(), Disp_Member);
		action.isDisplayed(getDriver(), Disp_Member);
		
	}


	public void Logout() throws TimeoutException, InterruptedException {
		
		ActionDriver action = new ActionDriver();
		action.click(getDriver(), Icon_btn);
		Thread.sleep(3000);
		action.click(getDriver(), Logout_btn);
	}
}