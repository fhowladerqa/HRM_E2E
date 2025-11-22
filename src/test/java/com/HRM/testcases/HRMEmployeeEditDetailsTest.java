package com.HRM.testcases;





import org.testng.annotations.AfterMethod;
//import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.HRM.Base.BaseClass;
import com.HRM.PageObjects.HRMEmployeeEditDetails;
import com.HRM.PageObjects.HRMValidPage;
import com.HRM.Utility.ExcelLibraryData;
import com.HRM.Utility.ExtentManager;





public class HRMEmployeeEditDetailsTest extends BaseClass {

	private HRMEmployeeEditDetails empdetails;
	private HRMValidPage logout;
	
	
	@Parameters({ "browser", "URL" })
	@BeforeMethod(groups = {"Smoke","Sanity"}) 
	public void setupPage(String browser, String url) {
		launchApp(browser, url);
		empdetails = new HRMEmployeeEditDetails();
		logout = new HRMValidPage();

	}
	
	@AfterMethod(groups = {"Smoke","Sanity"})
	public void teardown() {
		getDriver().quit();
	}

	@Test(groups = {"Smoke","Sanity"} , dataProviderClass = ExcelLibraryData.class, dataProvider = "bvttest")
	public void Edit_HRM(String uname, String pswd, String first_name, String middie_name, String last_name, String emp_id, String otherid, String driv_Lic, String exp_date) throws Throwable {

		Logger.info("Browser is opening and navigates to OrangeHRMPage");
		ExtentManager.logStep("Browser is opening and navigates to OrangeHRMPage");
		//empdetails = new HRMEmployeeEditDetails();
		//logout = new HRMValidPage();
		Logger.info("Valid Credentials are entered on page!!");
		ExtentManager.logStep("Valid Credentials are entered on page!!");
		empdetails.Existing_HRM_Emp(uname, pswd, first_name, middie_name, last_name, emp_id, otherid, driv_Lic, exp_date);
		Logger.info("Customer's details are displaying on page!");
		ExtentManager.logStep("Customer's details are displaying on page!");
		Logger.info("Customer's details are saved on a page!");
		ExtentManager.logStep("Customer's details are saved on a page!");
		logout.Logout();
		Logger.info("Browser closes!");
		ExtentManager.logStep("Logged out Successfully!");
	}

}
