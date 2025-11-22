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

//import com.HRM.actiondriver.Action;
import com.HRM.actiondriver.ActionDriver;

public class HRM_Membership extends BaseClass {
	
	@FindBy(xpath = "//input[@placeholder='Username']")
	WebElement username;
	
	//@FindBy(xpath = "//input[@placeholder='username']")
	//WebElement username;

	@FindBy(xpath = "//input[@placeholder='Password']")
	WebElement password;

	//@FindBy(xpath = "//input[@placeholder='password']")
	//WebElement password;
	
	@FindBy(xpath = "//button[@type='submit']")
	WebElement Submit;
	
	@FindBy(xpath = "//span[contains(normalize-space(),'My Info')]")
	WebElement My_Info;
	
	@FindBy(xpath = "//a[text()='Memberships']")
	WebElement Memberships;
	
	@FindBy(xpath = "(//button[@type='button'][normalize-space()='Add'])[1]")
	WebElement Add_Membership;
	
	@FindBy(xpath = "//div[@class='oxd-grid-3 orangehrm-full-width-grid']//div[1]//div[1]//div[2]//div[1]//div[1]//div[2]//i[1]")
	WebElement Text_Arrow;
	
	@FindBy(xpath = "//*[text()='British Computer Society (BCS)']")
	WebElement Membership_Name;
	
	@FindBy(xpath = "//div[@class='orangehrm-edit-employee-content']//div[2]//div[1]//div[2]//div[1]//div[1]//div[2]//i[1]")
	WebElement Text_Arrow2;
	
	@FindBy(xpath = "//span[contains(text(),'Company')]")
	//@FindBy(xpath = "(//div[contains(text(),'Company')])[1]")
	WebElement Paid_By;
	
	@FindBy(xpath = "/html[1]/body[1]/div[1]/div[1]/div[2]/div[2]/div[1]/div[1]/div[1]/div[2]/div[1]/form[1]/div[1]/div[1]/div[3]/div[1]/div[2]/input[1]")
	WebElement Subs_Amount;
	
	@FindBy(xpath = "//div[4]//div[1]//div[2]//div[1]//div[1]//div[2]//i[1]")
	WebElement Text_Arrow3;
	
	@FindBy(xpath = "//span[contains(text(),'Bahamian Dollar')]")
	//@FindBy(xpath = "(//div[contains(text(),'Bahamian Dollar')])[1]")
	WebElement Currency;
	
	@FindBy(xpath = "//div[5]//div[1]//div[2]//div[1]//div[1]//input[1]")
	WebElement Comm_Date;
	
	@FindBy(xpath = "(//div[6]//div[1]//div[2]//div[1]//div[1]//input[1]")
	WebElement Renew_Date;
	
	//@FindBy(xpath = "((//button[normalize-space()='Save'])[1]")
	@FindBy(xpath = "//button[normalize-space()='Save']")
	WebElement Save;
	
	@FindBy(xpath = "//div[contains(text(),'British Computer Society (BCS)')]")
	WebElement Membership_Disp;
	
	//@FindBy(xpath = "(//button[@type='button'][normalize-space()='Add'])[2]")
	//WebElement Add2;
	
	@FindBy(xpath = "//div[@class='orangehrm-attachment']//button[@type='button'][normalize-space()='Add']")
	WebElement Add2;
	
	@FindBy(xpath = "//div[normalize-space()='Browse']")
	WebElement Browse_btn;
	
	@FindBy(xpath = "(//button[normalize-space()='Save']")
	WebElement Save_btn2;
	
	@FindBy(xpath = "//div[contains(text(),'Banking_Interview_Questions.txt')]")
	WebElement File_Disp;
	
	@FindBy(xpath = "//body/div[@id='app']/div[@class='oxd-layout orangehrm-upgrade-layout']/div[@class='oxd-layout-container']/div[@class='oxd-layout-context']/div[@class='orangehrm-background-container']/div[@class='orangehrm-card-container']/div[@class='orangehrm-edit-employee']/div[@class='orangehrm-edit-employee-content']/div[@class='orangehrm-container']/div[@role='table']/div[@role='rowgroup']/div[@class='oxd-table-card']/div[@role='row']/div[@role='cell']/div[@class='oxd-table-cell-actions']/button[1]/i[1]")
	WebElement Del_Mem;
	
	@FindBy(xpath = "//button[normalize-space()='Yes, Delete']")
	WebElement Yes_Delete;
	
	@FindBy(xpath = "//div[@role='rowgroup']//div[2]//div[1]//div[8]//div[1]//button[2]//i[1]")
	WebElement Del_File;
	
	
	public HRM_Membership() {
		
		PageFactory.initElements(getDriver(), this);
	}
	
	public void New_Member(String uname, String pswd, String mem_name, String paid_by, String Subs_Amt, String curr, String com_date, String Ren_date) throws Throwable {
		ActionDriver action = new ActionDriver();
		action.ExplicitWait(getDriver(), username);
		action.type(username, uname);
		action.ExplicitWait(getDriver(), password);
		action.type(password, pswd);
	
		//action.ExplicitWait(getDriver(), Submit);
		action.click(getDriver(), Submit);
		
		//action.ExplicitWait(getDriver(), Submit);
		//action.fluentWait(getDriver(), My_Info, 10);
		action.click(getDriver(), My_Info);
		//ActionDriver action5 = new ActionDriver();
	
		staticWait(15);
		action.click(getDriver(), Memberships);
			
			action.ExplicitWait(getDriver(), Add_Membership);
			action.click(getDriver(), Add_Membership);
			
			//action.fluentWait(getDriver(), Text_Arrow, 5);
			action.click(getDriver(), Text_Arrow);
			
			staticWait(15);
			action.click(getDriver(), Membership_Name);
			
			action.click(getDriver(), Text_Arrow2);
			
			//Thread.sleep(3000);
			//action.fluentWait(getDriver(), Paid_By, 10);
			action.ActionsClick(getDriver(), Paid_By);
			//action.fluentWait(getDriver(), Paid_By, 10);
			
			Thread.sleep(3000);
			//action.fluentWait(getDriver(), Subs_Amount, 10);
			action.type(Subs_Amount, Subs_Amt);
			
			action.click(getDriver(), Text_Arrow3);
			//action.ExplicitWait(getDriver(), Currency);
			action.ActionsClick(getDriver(), Currency);
			staticWait(15);
			action.type(Comm_Date, com_date);
			//action.ExplicitWait(getDriver(), Renew_Date);
			action.type(Renew_Date, Ren_date);
			staticWait(15);
			action.JSClick(getDriver(), Save);
			
			//action.fluentWait(getDriver(), Membership_Disp, 15);
			action.isDisplayed(getDriver(), Membership_Disp);
	}
		public void UploadFile() throws TimeoutException, InterruptedException, AWTException {
			Thread.sleep(3000);
			ActionDriver action = new ActionDriver();
			action.click(getDriver(), Add2);
			staticWait(15);
			//Action action2 = new Action();
			action.click(getDriver(), Browse_btn);
			staticWait(15);
			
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
			
			staticWait(10);
			
			//Action action3 = new Action();
			action.click(getDriver(), Save);
			Thread.sleep(5000);
			//Action action4 = new Action();
			//action.ImplicitWait(2000);
			//Action action5 = new Action();
			action.isDisplayed(getDriver(), File_Disp);
			
			}
			
			public void Delete() throws TimeoutException, InterruptedException {
				
				
				
				staticWait(10);
				try {
					ActionDriver action = new ActionDriver();
					action.JSClick(getDriver(), Del_Mem);
				} catch (Throwable e) {
				
					e.printStackTrace();
				}
				try {
					ActionDriver action2 = new ActionDriver();
					action2.JSClick(getDriver(), Yes_Delete);
				} catch (Throwable e) {
					
					e.printStackTrace();
				}
				try {
					ActionDriver action3 = new ActionDriver();
					staticWait(10);
					action3.JSClick(getDriver(), Del_File);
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
		}
		
	
	

	
	


