package com.HRM.testcases;


import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;


import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.HRM.Base.BaseClass;
import com.HRM.PageObjects.HRMValidPage;
import com.HRM.PageObjects.OrangeHRMEmployeeDetails;
import com.HRM.Utility.ExcelLibraryData;
import com.HRM.Utility.ExtentManager;



public class OrangeHRMEmpDetailsTest extends BaseClass {

	private HRMValidPage loginCredentials;
	private OrangeHRMEmployeeDetails empdetails;
	

	@Parameters({ "browser", "URL" })
	@BeforeMethod(groups = "Sanity")
	public void setup(String browser, String url) {
		
		launchApp(browser, url);
		empdetails = new OrangeHRMEmployeeDetails();
		loginCredentials = new HRMValidPage();

	}
	
	@AfterMethod(groups = {"Regression","Sanity"})
	public void teardown() {
		getDriver().quit();
	}

	
	@Test(groups = "Sanity", dataProviderClass = ExcelLibraryData.class, dataProvider = "bvttest")
	public void LoginTestData(String uname, String password) throws Throwable {

		
		//empdetails = new OrangeHRMEmployeeDetails();
		//loginCredentials = new HRMValidPage();
		Logger.info("Browser is opening and navigates to OrangeHRMPage");
		ExtentManager.logStep("Browser is opening and navigates to OrangeHRMPage");
		loginCredentials.login(uname, password);
		ExtentManager.logStep("Navigating to Login Page entering username and password");
		Logger.info("Valid Credentials are entered on page!!");
		ExtentManager.logStep("Valid Credentials are entered on page!!");
		// Action action = new Action();
		empdetails.Emp_Details();
		Logger.info("Customer's details are displaying on page!");
		ExtentManager.logStep("Customer's details are displaying on page!");
		Logger.info("Browser closes!");
		loginCredentials.Logout();
		ExtentManager.logStep("Logged out Successfully!");

	}
}
