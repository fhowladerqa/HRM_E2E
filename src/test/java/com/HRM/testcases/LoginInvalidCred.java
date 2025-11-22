package com.HRM.testcases;



import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.HRM.Base.BaseClass;
import com.HRM.PageObjects.InvalidLogin;
import com.HRM.Utility.ExcelLibraryData;
import com.HRM.Utility.ExtentManager;


///Invalid Credentials

public class LoginInvalidCred extends BaseClass {

	private InvalidLogin negativeTestcase;
	
	@Parameters({ "browser", "URL" })
	@BeforeMethod(groups = {"Smoke"}) 
	public void setup(String browser, String url) {
		launchApp(browser, url);
		negativeTestcase = new InvalidLogin();

	}
	
	@AfterMethod(groups = {"Smoke"})
	public void teardown() {
		getDriver().quit();
	}

	
	@Test(groups = {"Smoke"} , dataProviderClass = ExcelLibraryData.class, dataProvider = "bvttest")
	public void InvalidData(String uname, String password) throws Exception {

		//negativeTestcase = new InvalidLogin();
		Logger.info("Browser is opening and navigates to OrangeHRMPage");
		ExtentManager.logStep("Browser is opening and navigates to OrangeHRMPage");
		boolean Logo = negativeTestcase.validateLogo();
		Assert.assertTrue(Logo);

		try {
			negativeTestcase.InvalidLoginCred(uname, password);
			ExtentManager.logStep("Navigating to Login Page entering invalid username and invalid password");
		} catch (Throwable e) {

			e.printStackTrace();
		}
		Logger.info("Invalid Credentials are entered on page!!");
		ExtentManager.logStep("Navigating to Login Page entering invalid username and invalid password");
		boolean warning = negativeTestcase.negativeCredentials();
		Assert.assertTrue(warning);
		Logger.info("Warning message is displaying page after login with invalid credentials");
		ExtentManager.logStep("Warning message is displaying page after login with invalid credentials");
		Logger.info("Browser closes!");
		ExtentManager.logStep("Browser closes!");

	}

}
