package com.HRM.testcases;


import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.HRM.Base.BaseClass;
import com.HRM.PageObjects.HRMJobHistory;
import com.HRM.PageObjects.HRMValidPage;
import com.HRM.Utility.ExcelLibraryData;
import com.HRM.Utility.ExtentManager;

public class HRMJobHistoryTest extends BaseClass {

	private HRMValidPage validlogin;
	private HRMJobHistory job_history;
	

	@Parameters({ "browser", "URL" })
	@BeforeMethod(groups = {"Sanity"})
	public void setup(String browser, String url) {
		launchApp(browser, url);
		validlogin = new HRMValidPage();
		job_history = new HRMJobHistory();

	}
	
	@AfterMethod(groups = {"Sanity"})
	public void teardown() {
		getDriver().quit();
	}

	
	@Test(groups = "Sanity",dataProviderClass = ExcelLibraryData.class, dataProvider = "bvttest")
	public void LoginTestData(String uname, String password) throws Throwable {

		Logger.info("Browser is opening and navigates to OrangeHRMPage");
		ExtentManager.logStep("Browser is opening and navigates to OrangeHRMPage");
		validlogin.login(uname, password);
		ExtentManager.logStep("Navigating to Login Page entering username and password");
		Logger.info("Valid Credentials are entered and navigates to HRM page!");
		job_history.VerJobHistory();
		boolean verJobHist = job_history.VerifyJobhistory();
		Assert.assertTrue(verJobHist);
		Logger.info("Job history page is being displayed");
		ExtentManager.logStep("Job history page is being displayed");
		validlogin.Logout();
		ExtentManager.logStep("Logged out Successfully!");
		Logger.info("Browser closes!");

	}

}