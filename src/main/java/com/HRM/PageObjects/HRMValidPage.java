package com.HRM.PageObjects;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.net.UrlChecker.TimeoutException;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.HRM.Base.BaseClass;
import com.HRM.actiondriver.ActionDriver;

public class HRMValidPage extends BaseClass {

	@FindBy(xpath = "//input[@placeholder='Username']")
	WebElement username;

	@FindBy(xpath = "//input[@placeholder='Password']")
	WebElement password;

	@FindBy(xpath = "//button[@type='submit']")
	WebElement submit_btn;

	@FindBy(xpath = "//img[@alt='client brand banner']")
	WebElement VerifyHRM;

	@FindBy(xpath = "//i[@class='oxd-icon bi-caret-down-fill oxd-userdropdown-icon']")
	WebElement Icon_btn;

	@FindBy(xpath = "//a[normalize-space()='Logout']")
	WebElement Logout_btn;

	public HRMValidPage() {

		PageFactory.initElements(getDriver(), this);
	}

	public void login(String uname, String pswd) throws Throwable {
		ActionDriver action = new ActionDriver();
		action.type(username, uname);
		ActionDriver action2 = new ActionDriver();
		action2.type(password, pswd);
		ActionDriver action3 = new ActionDriver();
		action3.fluentWait(getDriver(), submit_btn, 10);
		//Action.click(getDriver(), submit_btn);

	}

	public boolean VerifyPage() throws Exception {

		ActionDriver action = new ActionDriver();
		return action.isDisplayed(getDriver(), VerifyHRM);
	}

	public void Logout() throws TimeoutException, InterruptedException {
		
		
		ActionDriver action = new ActionDriver();
		action.ExplicitWait(getDriver(), Icon_btn);
		action.click(getDriver(), Icon_btn);
		staticWait(5);
		
		action.click(getDriver(), Logout_btn);
	}

}
