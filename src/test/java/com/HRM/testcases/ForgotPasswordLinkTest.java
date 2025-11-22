package com.HRM.testcases;




import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.HRM.Base.BaseClass;
import com.HRM.PageObjects.ForgotPasswordLink;
import com.HRM.Utility.ExcelLibraryData;
import com.HRM.Utility.ExtentManager;





public class ForgotPasswordLinkTest extends BaseClass {
	
	private ForgotPasswordLink forgotpwlink;
	
	

	@Parameters({ "browser", "URL" })
	@BeforeMethod(groups = {"Smoke"})
	public void setup(String browser, String url) {
		launchApp(browser, url);
		forgotpwlink = new ForgotPasswordLink();
	}
	
	@AfterMethod(groups = {"Smoke"})
	public void teardown() {
		getDriver().quit();
	}
	
	@Test(groups = {"Smoke"}, dataProviderClass = ExcelLibraryData.class, dataProvider = "bvttest")
	public void ForgotPassword(String uname) throws Throwable {
		
		Logger.info("Browser is opening and navigates to OrangeHRMPage");
		//forgotpwlink = new ForgotPasswordLink();
		
		forgotpwlink.Forgot_Pass();
		ExtentManager.logStep("Forgot password is clicked to reset the password");
		Logger.info("Forgot Password Link in clicked to reset the password");
		forgotpwlink.ForGotPW(uname);
		ExtentManager.logStep("User enters a valid username in a text field");
		Logger.info("Username is entered into a text field");
		forgotpwlink.Messages_Displayed();
		ExtentManager.logStep("The text of 'Reset Password link sent successfully' shall display on page.");
		ExtentManager.logStep("Another text on the bottom displays 'A reset password link has been sent to you via email'");
		Logger.info("The messages should display at the end of the test steps!!");
		
	}

}


