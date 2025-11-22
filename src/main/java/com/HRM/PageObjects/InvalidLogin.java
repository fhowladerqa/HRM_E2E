/**
 * 
 */
package com.HRM.PageObjects;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.net.UrlChecker.TimeoutException;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.HRM.Base.BaseClass;
import com.HRM.actiondriver.ActionDriver;

/*Faris*
 * 
 */
public class InvalidLogin extends BaseClass {

	@FindBy(xpath = "//img[@alt='company-branding']//parent::div[@class='orangehrm-login-branding']")
	WebElement OrangeHRM_Logo;

	@FindBy(xpath = "//input[@placeholder='Username']")
	WebElement Username;

	@FindBy(xpath = "//input[@placeholder='Password']")
	WebElement Password;

	@FindBy(xpath = "//button[@type='submit']")
	WebElement Login;

	@FindBy(xpath = "//p[text()='Invalid credentials']")
	WebElement CredentialsWarning;

	public InvalidLogin() {

		PageFactory.initElements(getDriver(), this);
	}

	public boolean validateLogo() throws Exception {
		
		ActionDriver action = new ActionDriver();
		return action.isDisplayed(getDriver(), OrangeHRM_Logo);
			
		}

	

	public void InvalidLoginCred(String Uid, String Pw) throws Throwable {
		ActionDriver action = new ActionDriver();
		action.type(Username, Uid);
		ActionDriver action2 = new ActionDriver();
		action2.type(Password, Pw);
		ActionDriver action3 = new ActionDriver();
		action3.click(getDriver(), Login);

	}

	public boolean negativeCredentials() throws TimeoutException, InterruptedException {
		staticWait(7);
		ActionDriver action = new ActionDriver();
		return action.isDisplayed(getDriver(), CredentialsWarning);

	}

}
