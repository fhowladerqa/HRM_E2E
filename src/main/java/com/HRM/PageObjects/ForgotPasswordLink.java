package com.HRM.PageObjects;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.net.UrlChecker.TimeoutException;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.HRM.Base.BaseClass;
import com.HRM.actiondriver.ActionDriver;

public class ForgotPasswordLink extends BaseClass {
	
	@FindBy(xpath = "//p[text()='Forgot your password? ']")
	WebElement Forgot_PW_Link;
	
	@FindBy(xpath = "//h6[contains(normalize-space(),'Reset Password')]")
	WebElement Reset_PW;
	
	@FindBy(xpath = "//input[contains(@placeholder,'Username')]")
	WebElement Username;
	
	@FindBy(xpath = "//button[text()=' Reset Password ']//parent::button[@type='submit']")
	WebElement Reset_PW_btn;
	
	@FindBy(xpath = "//p[text()='A reset password link has been sent to you via email.']")
	WebElement First_Message;
	
	@FindBy(xpath = "//p[text()='You can follow that link and select a new password.']")
	WebElement Second_Message;
	
	public ForgotPasswordLink() {
		
		PageFactory.initElements(getDriver(), this);
		
		
	}
	public void Forgot_Pass() throws Throwable {
		
		ActionDriver action = new ActionDriver();
		action.JSClick(getDriver(), Forgot_PW_Link);
		ActionDriver action2 = new ActionDriver();
		action2.ImplicitWait(5000);
		ActionDriver action3 = new ActionDriver();
		action3.isDisplayed(getDriver(), Reset_PW);
	}
	
	public void ForGotPW(String uid) throws TimeoutException {
		try {
			ActionDriver action = new ActionDriver();
			action.type(Username, uid);
		} catch (Throwable e) {
		
			e.printStackTrace();
		}
		ActionDriver action2 = new ActionDriver();
		action2.click(getDriver(), Reset_PW_btn);
		ActionDriver action3 = new ActionDriver();
		action3.ImplicitWait(5000);
	}
	
	public void Messages_Displayed() throws InterruptedException, TimeoutException {
		
		ActionDriver action = new ActionDriver();
		action.isDisplayed(getDriver(), First_Message);
		staticWait(5);
		ActionDriver action2 = new ActionDriver();
		action2.isDisplayed(getDriver(), Second_Message);
	}
}
