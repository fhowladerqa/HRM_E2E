package com.HRM.testcases;


import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;


import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.HRM.Base.BaseClass;
import com.HRM.PageObjects.HRMAddNewUser;

import com.HRM.Utility.ExcelLibraryData;
import com.HRM.Utility.ExtentManager;



public class HRMAddNewUserTest extends BaseClass {

	private HRMAddNewUser AddingNewUser;
	//private HRMValidPage logout;

	

	@Parameters({ "browser", "URL" })
	@BeforeMethod(groups = {"Regression"})
	public void setup(String browser, String url) {
		launchApp(browser, url);
		AddingNewUser = new HRMAddNewUser();

	}
	
	@AfterMethod(groups = {"Regression"})
	public void teardown() {
		getDriver().quit();
	}

	
	@Test(groups = {"Regression"}, dataProviderClass = ExcelLibraryData.class, dataProvider = "bvttest")
	public void New_Employee(String uname, String pswd, String first_name, String middle_name, String last_name, String emp_id, String uid, String pw, String conf_pw) throws Throwable {

		//AddingNewUser = new HRMAddNewUser();
		Logger.info("Browser is opening and navigates to OrangeHRMPage");
		AddingNewUser.New_EmployeeHRM(uname, pswd, first_name, middle_name, last_name, emp_id, uid, pw, conf_pw);
		ExtentManager.logStep("Navigating to Login Page entering username and password");
		Logger.info("Valid Credentials are entered and navigates to HRM page!");
		ExtentManager.logStep("New User's populate fields are displaying on page!");
		Logger.info("New User's populate fields are displaying on page!");
		ExtentManager.logStep("New User's fields are filled on this page!");
		Logger.info("New User's fields are filled on this page!");
		boolean verEmpAdd = AddingNewUser.New_Details();
		ExtentManager.logStep("New User's fields are filled on this page!");
		Logger.info("New User's text fields are displaying on page!");
		ExtentManager.logStep("New User's text fields are displaying on page!");
		Thread.sleep(4000);
		Assert.assertTrue(verEmpAdd);
		boolean newcustAdd = AddingNewUser.verifyNewCustAdded();
		Thread.sleep(3000);
		Assert.assertTrue(newcustAdd);
		Logger.info("New HRM Employee's Personal Details are displayed on page!!");
		ExtentManager.logStep("New HRM Employee's Personal Details are displayed on page!!");
		Thread.sleep(4000);
		AddingNewUser.Logout();
		ExtentManager.logStep("Logged out Successfully!");
		Logger.info("Browser closes!");
		
	}
	
	
	
}