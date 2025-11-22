package com.HRM.PageObjects;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.net.UrlChecker.TimeoutException;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.HRM.Base.BaseClass;
import com.HRM.actiondriver.ActionDriver;

public class HRMSalaryDetails extends BaseClass {
	
	@FindBy(xpath = "//input[@placeholder='Username']")
	WebElement username;

	@FindBy(xpath = "//input[@placeholder='Password']")
	WebElement password;

	@FindBy(xpath = "//button[@type='submit']")
	WebElement Submit;
	
	@FindBy(xpath = "//span[text()='PIM']")
	WebElement PIM;

	@FindBy(xpath = "/html[1]/body[1]/div[1]/div[1]/div[2]/div[2]/div[1]/div[1]/div[2]/form[1]/div[1]/div[1]/div[1]/div[1]/div[2]/div[1]/div[1]/input[1]")
	WebElement Emp_Name;
	
	@FindBy(xpath = "//button[text()=' Search ']")
	WebElement Search_btn;
	
	@FindBy(xpath = "(//i[@class='oxd-icon bi-pencil-fill'])[1]")
	WebElement Fill_Edit;
	
	@FindBy(xpath = "//h6[normalize-space()='Personal Details']")
	WebElement Details_Disp;
	
	@FindBy(xpath = "//a[normalize-space()='Salary']")
	WebElement Salary;
	
	@FindBy(xpath = "//h6[contains(normalize-space(),'Assigned Salary')]")
	WebElement Ver_Salary;

	@FindBy(xpath = "(//button[@type='button'][normalize-space()='Add'])[1]")
	WebElement Add_Btn;
	
	@FindBy(xpath = "/html[1]/body[1]/div[1]/div[1]/div[2]/div[2]/div[1]/div[1]/div[1]/div[2]/div[1]/form[1]/div[1]/div[1]/div[1]/div[1]/div[2]/input[1]")
	WebElement Sal_Compo;
	
	@FindBy(xpath = "/html[1]/body[1]/div[1]/div[1]/div[2]/div[2]/div[1]/div[1]/div[1]/div[2]/div[1]/form[1]/div[1]/div[1]/div[2]/div[1]/div[2]/div[1]/div[1]/div[2]/i[1]")
	WebElement Arrow_1;
	
	@FindBy(xpath = "//span[normalize-space()='Grade 2']")
	WebElement Pay_Grade;
	
	@FindBy(xpath = "/html[1]/body[1]/div[1]/div[1]/div[2]/div[2]/div[1]/div[1]/div[1]/div[2]/div[1]/form[1]/div[1]/div[1]/div[3]/div[1]/div[2]/div[1]/div[1]/div[2]/i[1]")
	WebElement Arrow_2;
	
	@FindBy(xpath = "//span[normalize-space()='Bi Weekly']")
	WebElement Pay_Frequency;
	
	@FindBy(xpath = "/html[1]/body[1]/div[1]/div[1]/div[2]/div[2]/div[1]/div[1]/div[1]/div[2]/div[1]/form[1]/div[1]/div[1]/div[4]/div[1]/div[2]/div[1]/div[1]/div[2]/i[1]")
	WebElement Arrow_3;
	
	@FindBy(xpath = "//span[normalize-space()='United States Dollar']")
	WebElement Curency;
	
	@FindBy(xpath = "//div[5]//div[1]//div[2]//input[1]")
	WebElement Amount;
	
	@FindBy(xpath = "/html[1]/body[1]/div[1]/div[1]/div[2]/div[2]/div[1]/div[1]/div[1]/div[2]/div[1]/form[1]/div[2]/div[1]/div[1]/div[1]/div[2]/textarea[1]")
	WebElement Comments;
	
	@FindBy(xpath = "//span[@class='oxd-switch-input oxd-switch-input--active --label-right']")
	WebElement Dir_Depo_Det;
	
	@FindBy(xpath = "/html[1]/body[1]/div[1]/div[1]/div[2]/div[2]/div[1]/div[1]/div[1]/div[2]/div[1]/form[1]/div[4]/div[1]/div[1]/div[1]/div[2]/input[1]")
	WebElement Account_Num;
	
	@FindBy(xpath = "/html[1]/body[1]/div[1]/div[1]/div[2]/div[2]/div[1]/div[1]/div[1]/div[2]/div[1]/form[1]/div[4]/div[1]/div[2]/div[1]/div[2]/div[1]/div[1]/div[2]/i[1]")
	WebElement Arrow_4;
	
	@FindBy(xpath = "//span[normalize-space()='Checking']")
	WebElement AccType;
	
	@FindBy(xpath = "/html[1]/body[1]/div[1]/div[1]/div[2]/div[2]/div[1]/div[1]/div[1]/div[2]/div[1]/form[1]/div[4]/div[2]/div[1]/div[1]/div[2]/input[1]")
	WebElement Rout_Num;
	
	@FindBy(xpath = "/html[1]/body[1]/div[1]/div[1]/div[2]/div[2]/div[1]/div[1]/div[1]/div[2]/div[1]/form[1]/div[4]/div[2]/div[2]/div[1]/div[2]/input[1]")
	WebElement Amount_Sal;
	
	@FindBy(xpath = "//button[normalize-space()='Save']")
	WebElement Save;
	
	@FindBy(xpath = "(//button[@type='button'][normalize-space()='Add'])[2]")
	WebElement Add2;
	
	@FindBy(xpath = "//div[normalize-space()='Browse']")
	WebElement Browse_btn;
	
	@FindBy(xpath = "(//button[normalize-space()='Save'])[1]")
	WebElement Save_btn2;
	
	@FindBy(xpath = "//div[contains(text(),'Banking_Interview_Questions.txt')]")
	WebElement File_Disp;
	
	@FindBy(xpath = "/html[1]/body[1]/div[1]/div[1]/div[2]/div[2]/div[1]/div[1]/div[1]/div[2]/div[3]/div[1]/div[2]/div[1]/div[1]/div[7]/div[1]/button[1]/i[1]")
	WebElement Del_Sal;
	
	@FindBy(xpath = "//button[normalize-space()='Yes, Delete']")
	WebElement Yes_Delete;
	
	@FindBy(xpath = "/html[1]/body[1]/div[1]/div[1]/div[2]/div[2]/div[1]/div[1]/div[1]/div[2]/div[5]/div[3]/div[1]/div[2]/div[1]/div[1]/div[8]/div[1]/button[2]/i[1]")
	WebElement Del_File;
	
	@FindBy(xpath = "//i[@class='oxd-icon bi-caret-down-fill oxd-userdropdown-icon']")
	WebElement Icon_btn;

	@FindBy(xpath = "//a[normalize-space()='Logout']")
	WebElement Logout;

	public HRMSalaryDetails() {

		PageFactory.initElements(getDriver(), this);
	}
	
	public void Salary_Component(String uname, String pswd, String employee, String sal_compo, String pay_grade, String pay_freq, String Curren, String Amt, String Comm, String Acct_N, String A_Ty, String Rou_Num, String Amunt) throws Throwable {
		
		ActionDriver action = new ActionDriver();
		action.type(username, uname);
		action.ExplicitWait(getDriver(), password);
		action.type(password, pswd);
		action.click(getDriver(), Submit);
		try {
			staticWait(5);
			action.JSClick(getDriver(), PIM);
		} catch (Throwable e) {
			e.printStackTrace();
		}
		
		action.type(Emp_Name, employee);
		
		staticWait(10);
		action.click(getDriver(), Search_btn);
		
		///Select a validated Employee on bottom of the screen
		action.ImplicitWait(2000);
		action.click(getDriver(), Fill_Edit);
		staticWait(5);
		action.isDisplayed(getDriver(), Details_Disp);
		
		//Click Salary Link..
		action.JSClick(getDriver(), Salary);
		staticWait(5);
		action.isDisplayed(getDriver(), Ver_Salary);
		
		///Click Add button for adding new Salary Component...
		try {
			action.click(getDriver(), Add_Btn);
			staticWait(5);
		} catch (Throwable e) {
			e.printStackTrace();
		}
		///Type Salary Component
		try {
			action.type(Sal_Compo, sal_compo);
		} catch (Throwable e) {
			
			e.printStackTrace();
		}
		//Select a pay grade..
		staticWait(10);
		action.click(getDriver(), Arrow_1);
		staticWait(3);
		action.ActionsClick(getDriver(), Pay_Grade);
		
		
		 
		//Select Pay Frequency..
		 action.fluentWait(getDriver(), Arrow_2, 10);
		 action.click(getDriver(), Pay_Frequency);
		 
		///Select Currency..
		 action.click(getDriver(), Arrow_3);
		 staticWait(5);
		 action.ActionsClick(getDriver(), Curency);
		 //Fill in Amount Text Field
		 try {
			action.type(Amount, Amt);
		} catch (Throwable e) {
			
			e.printStackTrace();
		}
		 //Type in Comments text field
		 try {
			 staticWait(5);
			 action.type(Comments, Comm);
		} catch (Throwable e) {
			
			e.printStackTrace();
		}
		action.fluentWait(getDriver(), Dir_Depo_Det, 10);
		 //Type in Account Number
		 action.type(Account_Num, Acct_N);
		 staticWait(5);
		
		 //Click Fourth Arrow
		 action.click(getDriver(), Arrow_4);
		
		
		action.click(getDriver(), AccType);
		 
		action.type(Rout_Num, Rou_Num);
		staticWait(3);
		action.type(Amount_Sal, Amunt);
		 action.click(getDriver(), Save);
		 action.ImplicitWait(6000);
		
	}
	
	public void UploadFile() throws TimeoutException, InterruptedException, AWTException {
		Thread.sleep(3000);
		ActionDriver action = new ActionDriver();
		action.click(getDriver(), Add2);
		staticWait(3);
		
		action.click(getDriver(), Browse_btn);
		staticWait(3);
		
		Robot robot = new Robot();
		
		///Store the path of the file to be uploaded using StringSelection class object
		
		StringSelection filepath = new StringSelection("C:\\Users\\faris\\Banking_Interview_Questions.txt");
		
		//Copy above path to clipboard
		
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(filepath, null);
		
		///Press CTRL
		robot.keyPress(KeyEvent.VK_CONTROL);
		Thread.sleep(1000);
		
		///Press V key
		robot.keyPress(KeyEvent.VK_V);
		Thread.sleep(1000);
		
		//Release V key
		robot.keyRelease(KeyEvent.VK_V);
		
		//Release CTRL
		robot.keyRelease(KeyEvent.VK_CONTROL);
		
		//Press Enter
		robot.keyPress(KeyEvent.VK_ENTER);
		
		//Release ENTER
		robot.keyRelease(KeyEvent.VK_ENTER);
		
		Thread.sleep(1000);
		
		ActionDriver action3 = new ActionDriver();
		action3.click(getDriver(), Save);
		ActionDriver action4 = new ActionDriver();
		action4.ImplicitWait(2000);
		ActionDriver action5 = new ActionDriver();
		action5.isDisplayed(getDriver(), File_Disp);
		
		}
		
		public void Delete() throws TimeoutException, InterruptedException {
			
			Thread.sleep(3000);
			try {
				ActionDriver action = new ActionDriver();
				action.JSClick(getDriver(), Del_Sal);
			} catch (Throwable e) {
			
				e.printStackTrace();
			}
			try {
				ActionDriver action = new ActionDriver();
				action.JSClick(getDriver(), Yes_Delete);
			} catch (Throwable e) {
				
				e.printStackTrace();
			}
			try {
				ActionDriver action = new ActionDriver();
				action.JSClick(getDriver(), Del_File);
			} catch (Throwable e) {
				
				e.printStackTrace();
			}
			Thread.sleep(2000);
			try {
				ActionDriver action4 = new ActionDriver();
				action4.JSClick(getDriver(), Yes_Delete);
			} catch (Throwable e) {
				
				e.printStackTrace();
			}
		}
	public void logout() throws TimeoutException, InterruptedException {
		
		Thread.sleep(2000);
		ActionDriver action = new ActionDriver();
		action.click(getDriver(), Icon_btn);
		
		ActionDriver action2 = new ActionDriver();
		action2.click(getDriver(), Logout);
	}
}