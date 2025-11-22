package com.HRM.testcases;


import org.testng.annotations.AfterMethod;

//import org.testng.Assert;

import org.testng.annotations.BeforeMethod;
//import org.testng.annotations.Ignore;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.HRM.Base.BaseClass;


import com.HRM.PageObjects.HRMValidPage;

import com.HRM.PageObjects.TerminateHRMEmp;
import com.HRM.Utility.ExcelLibraryData;
import com.HRM.Utility.ExtentManager;

public class TerminateHRMEmpTest extends BaseClass {
	
	private TerminateHRMEmp TerminateEmp;
	private HRMValidPage logout;
	
	
	
	
	@Parameters({ "browser", "URL" })
	@BeforeMethod(groups = {"Regression"})
	public void setup(String browser, String url) {
		launchApp(browser, url);
		TerminateEmp = new TerminateHRMEmp();
		logout = new HRMValidPage();

	}
	
	@AfterMethod(groups = {"Regression","Sanity"})
	public void teardown() {
		getDriver().quit();
	}

	
	
	//@Ignore
	@Test(groups = {"Regression"},dataProviderClass = ExcelLibraryData.class, dataProvider = "bvttest")
	public void LoginTestData2(String uname, String pswd, String date, String Reason, String note) throws Throwable {

		//TerminateEmp = new TerminateHRMEmp();
		//logout = new HRMValidPage();
		Logger.info("Browser is opening and navigates to OrangeHRMPage");
		ExtentManager.logStep("Browser is opening and navigates to OrangeHRMPage");
		TerminateEmp.LoginTermData(uname, pswd, date, Reason, note);
		Logger.info("Valid Credentials are entered and navigates to HRM page!");
		ExtentManager.logStep("Valid Credentials are entered and navigates to HRM page!");
		Logger.info("HRM employees records are displaying under Employee Information and Records Found");
		ExtentManager.logStep("HRM employees records are displaying under Employee Information and Records Found");
		Logger.info("HRM employee's Personal Details are displayed on page!");
		ExtentManager.logStep("HRM employee's Personal Details are displayed on page!");
		Logger.info("Job Link is clicked and Job Histpry Page is displayed on page!!");
		ExtentManager.logStep("Job Link is clicked and Job Histpry Page is displayed on page!!");
		Logger.info("Terminate Employment is clicked and should display Terminate Employment Page!!");
		ExtentManager.logStep("Terminate Employment is clicked and should display Terminate Employment Page!!");
		Logger.info("Terminate Employment is clicked and should display Terminate Employment Page!!");
		ExtentManager.logStep("Terminate Employment is clicked and should display Terminate Employment Page!!");
		Logger.info("Terminate Date, Terminate Reason and Note's are filled in Terminate Employment Page!!");
		ExtentManager.logStep("Terminate Date, Terminate Reason and Note's are filled in Terminate Employment Page!!");
		Logger.info("Save is clicked as the Employee is terminated");
		ExtentManager.logStep("Save is clicked as the Employee is terminated");
		Logger.info("Employee Termination / Activation shall be displayed on page!!");
		ExtentManager.logStep("Employee Termination / Activation shall be displayed on page!!");
		Logger.info("Activate Employment is clicked for the next Test Run");
		ExtentManager.logStep("Activate Employment is clicked for the next Test Run");
		logout.Logout();
		ExtentManager.logStep("Browser Closes!!");
		Logger.info("Browser Closes!!");
		
	}
		

}