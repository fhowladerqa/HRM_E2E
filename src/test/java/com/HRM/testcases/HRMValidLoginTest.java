package com.HRM.testcases;




import org.testng.Assert;
import org.testng.annotations.AfterMethod;

import org.testng.annotations.BeforeMethod;
//import org.testng.annotations.Listeners;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.HRM.Base.BaseClass;
import com.HRM.PageObjects.HRMValidPage;
import com.HRM.Utility.ExcelLibraryData;
import com.HRM.Utility.ExtentManager;
//import com.HRM.Utility.LoggerManager;
//import com.HRM.listeners.TestListener;

//@Listeners(TestListener.class)
public class HRMValidLoginTest extends BaseClass {
	
	
	private HRMValidPage validlogin;
	
	
	//public static final Logger logger = HRMValidLoginTest.Logger;
	@Parameters({ "browser", "URL" })
	@BeforeMethod(groups = {"Smoke"}) 
	public void setUpPages(String browser, String url) {
		launchApp(browser, url);
		validlogin = new HRMValidPage();
	}
	
	@AfterMethod(groups = {"Smoke"})
	public void teardown() {
		getDriver().quit();
	}


	@Test(groups = {"Smoke"} , dataProviderClass = ExcelLibraryData.class, dataProvider ="bvttest")
	public void LoginTestData(String uname, String password) throws Throwable {
		Logger.info("Browser is opening and navigates to OrangeHRMPage");
		ExtentManager.logStep("Browser is opening and navigates to OrangeHRMPage");
		//validlogin = new HRMValidPage();
		//boolean Logo = validlogin.validateLogo();
		//Assert.assertTrue(Logo);
		Logger.info("Logo is displaying on page!");
		validlogin.login(uname, password);
		ExtentManager.logStep("Navigating to Login Page entering username and password");
		Logger.info("Valid Credentials are entered on page!!");
		Logger.info("Navigates to HRM page!! ");
		ExtentManager.logStep("Verifying Logo is visible or not");
		Thread.sleep(3000);
		boolean verPage = validlogin.VerifyPage();
		Assert.assertTrue(verPage);
		Thread.sleep(2000);
		ExtentManager.logStep("Validation Successful");
		validlogin.Logout();
		ExtentManager.logStep("Logged out Successfully!");
		Logger.info("Browser closes!");
	}

}
