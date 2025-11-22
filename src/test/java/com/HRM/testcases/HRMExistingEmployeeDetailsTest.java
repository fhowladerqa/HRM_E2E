package com.HRM.testcases;




import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.HRM.Base.BaseClass;
import com.HRM.PageObjects.HRMExistingEmployeeDetails;
//import com.HRM.PageObjects.HRMValidPage;
//import com.HRM.PageObjects.HRMValidPage;
import com.HRM.Utility.ExcelLibraryData;
import com.HRM.Utility.ExtentManager;

public class HRMExistingEmployeeDetailsTest extends BaseClass {

	private HRMExistingEmployeeDetails existingEmp;
	//private HRMValidPage Logout;
	  

	@Parameters({ "browser", "URL" })
	@BeforeMethod(groups = {"Regression"})
	public void setup(String browser, String url) {
		launchApp(browser, url);
		existingEmp = new HRMExistingEmployeeDetails();

	}
	
	@AfterMethod(groups = {"Regression"})
	public void teardown() {
		getDriver().quit();
	}

	
	//@Ignore
	@Test(groups = {"Regression"}, dataProviderClass = ExcelLibraryData.class, dataProvider = "bvttest")
	public void Employee_Info(String usern, String pwd, String emp_name, String emp_id, String emp_status, String sup_name, String job_title, String sub_unit) throws Throwable {

		//existingEmp = new HRMExistingEmployeeDetails();
		Logger.info("Browser is opening and navigates to OrangeHRMPage");
		Logger.info("Valid Credentials are entvered on page!!");
		ExtentManager.logStep("Navigating to Login Page entering username and password");
		existingEmp.EnterExistingCust(usern, pwd, emp_name, emp_id, emp_status, sup_name, job_title, sub_unit);
		Logger.info("HRM Employee's informations are entered on PIM HRM page!!");
		ExtentManager.logStep("HRM Employee's informations are entered on PIM HRM page!!");
		existingEmp.Details();
		Logger.info("HRM Employee's Details are displaying on PIM HRM page!!");
		ExtentManager.logStep("HRM Employee's Details are displaying on PIM HRM page!!");
		existingEmp.Cont_Det();
		Logger.info("HRM Employee's Cont_Det details are displaying on PIM HRM page!!");
		ExtentManager.logStep("HRM Employee's Cont_Det details are displaying on PIM HRM page!!");
		existingEmp.Dependents();
		Logger.info("HRM Employee's Dependents details are displaying on PIM HRM page!!");
		ExtentManager.logStep("HRM Employee's Dependents details are displaying on PIM HRM page!!");
		existingEmp.Immigration();
		Logger.info("HRM Employee's Immigration details are displaying on PIM HRM page!!");
		ExtentManager.logStep("HRM Employee's Immigration details are displaying on PIM HRM page!!");
		existingEmp.job();
		Logger.info("HRM Employee's Job details are displaying on PIM HRM page!!");
		ExtentManager.logStep("HRM Employee's Job details are displaying on PIM HRM page!!");
		existingEmp.Salary();
		Logger.info("HRM Employee's Salary details are displaying on PIM HRM page!!");
		ExtentManager.logStep("HRM Employee's Salary details are displaying on PIM HRM page!!");
		existingEmp.Report();
		Logger.info("HRM Employee's Report details are displaying on PIM HRM page!!");
		ExtentManager.logStep("HRM Employee's Report details are displaying on PIM HRM page!!");
		existingEmp.Qualification();
		Logger.info("HRM Employee's Qualification details are displaying on PIM HRM page!!");
		ExtentManager.logStep("HRM Employee's Qualification details are displaying on PIM HRM page!!");
		existingEmp.Memeberships();
		Logger.info("HRM Employee's Membership details are displaying on PIM HRM page!!");
		ExtentManager.logStep("HRM Employee's Membership details are displaying on PIM HRM page!!");
		existingEmp.Logout();
		Logger.info("Browser closes as the test case has been executed!!");
		ExtentManager.logStep("Browser closes as the test case has been executed!!");
		
	}
	
}

