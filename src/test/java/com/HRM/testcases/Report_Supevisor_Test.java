package com.HRM.testcases;


import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;


import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.HRM.Base.BaseClass;
import com.HRM.PageObjects.HRMValidPage;
import com.HRM.PageObjects.Report_Supervisor;
import com.HRM.Utility.ExcelLibraryData;
import com.HRM.Utility.ExtentManager;





public class Report_Supevisor_Test extends BaseClass {
	
	private HRMValidPage validlogin;
	private Report_Supervisor reprtSupr; 
	
	
	@Parameters({ "browser", "URL" })
	@BeforeMethod(groups = {"Regression","Sanity"})
	public void setup(String browser, String url) {
		
		launchApp(browser, url);
		validlogin = new HRMValidPage();
		reprtSupr = new Report_Supervisor();
		

	}

	@AfterMethod(groups = {"Regression","Sanity"})
	public void teardown() {
		getDriver().quit();
	}
	
	//@Ignore
	@Test(groups = {"Regression","Sanity"}, dataProviderClass = ExcelLibraryData.class, dataProvider = "bvttest")
	public void LoginTestData(String uname, String password) throws Throwable {

		//validlogin = new HRMValidPage();
		//reprtSupr = new Report_Supervisor();
		Logger.info("Browser is opening and navigates to OrangeHRMPage");
		ExtentManager.logStep("Browser is opening and navigates to OrangeHRMPage");
		validlogin.login(uname, password);
		ExtentManager.logStep("Navigating to Login Page entering username and password");
		Logger.info("Valid Credentials are entered and navigates to HRM page!");
		ExtentManager.logStep("Valid Credentials are entered and navigates to HRM page!");
		reprtSupr.Report_To_SupvsR();
		Logger.info("The page is navigating to HRM Report to Supervisor Page!!");
		ExtentManager.logStep("The page is navigating to HRM Report to Supervisor Page!!");
		reprtSupr.Supvsr_Disp();
		Logger.info("Any one of the supervisor should be displayed on Report To Page!");
		ExtentManager.logStep("Any one of the supervisor should be displayed on Report To Page!");
		Logger.info("Assigned Supervisors, Assigned Subordinates and Attachments should be displayed!!");
		ExtentManager.logStep("Assigned Supervisors, Assigned Subordinates and Attachments should be displayed!!");
		validlogin.Logout();
		ExtentManager.logStep("Logged out Successfully!");
	}
	

}