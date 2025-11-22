package com.HRM.testcases;



import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.HRM.Base.BaseClass;

import com.HRM.PageObjects.HRMSalaryDetails;
//import com.HRM.PageObjects.HRM_Membership;
import com.HRM.Utility.ExcelLibraryData;
import com.HRM.Utility.ExtentManager;







public class HRMSalaryDetailsTest extends BaseClass {

	
	private HRMSalaryDetails salaryDetails;
	//private HRM_Membership newAttachment;

	

	@Parameters({ "browser", "URL" })
	@BeforeMethod(groups = {"Sanity"})
	public void setup(String browser, String url) {
		launchApp(browser, url);
		salaryDetails = new HRMSalaryDetails();

	}
	
	@AfterMethod(groups = {"Regression","Sanity"})
	public void teardown() {
		getDriver().quit();
	}

	

	@Test(groups = {"Sanity"}, dataProviderClass = ExcelLibraryData.class, dataProvider = "bvttest")
	public void Salary(String uname, String pswd, String employee, String sal_compo, String pay_grade, String pay_freq, String Curren, String Amt, String Comm, String Acct_N, String A_Ty, String Rou_Num, String Amunt) throws Throwable {

		//salaryDetails = new HRMSalaryDetails();
		//Fill_Det = new HRMExistingEmployeeDetails();
		Logger.info("Browser is opening and navigates to OrangeHRMPage");
		ExtentManager.logStep("Browser is opening and navigates to OrangeHRMPage");
		salaryDetails.Salary_Component(uname, pswd, employee, sal_compo, pay_grade, pay_freq, Curren, Amt, Comm, Acct_N, A_Ty, Rou_Num, Amunt);
		Logger.info("Valid Credentials are entered and navigates to HRM page!");
		ExtentManager.logStep("Valid Credentials are entered and navigates to HRM page!");
		Logger.info("Existing HRM Employee name is entered and informations are entered under Employee Information!!");
		ExtentManager.logStep("Existing HRM Employee name is entered and informations are entered under Employee Information!!");
		//Fill_Det.Details();
		Logger.info("HRM employee's Personal Details are displayed on page!");
		ExtentManager.logStep("HRM employee's Personal Details are displayed on page!");
		Logger.info("Salary Link is clicked and Salary Details are displayed on page!");
		ExtentManager.logStep("Salary Link is clicked and Salary Details are displayed on page!");
		Thread.sleep(3000);
		Logger.info("New Salary Component is added on page!!");
		ExtentManager.logStep("New Salary Component is added on page!!");
		salaryDetails.UploadFile();
		ExtentManager.logStep("New File is uploaded on Page!!");
		Logger.info("New File is uploaded on Page!!");
		salaryDetails.Delete();
		Logger.info("Salary Component and New Files are deleted for the next Test Run!!");
		ExtentManager.logStep("Salary Component and New Files are deleted for the next Test Run!!");
		salaryDetails.logout();
		Logger.info("Test Execution has been Completed!!");
		ExtentManager.logStep("Logged out Successfully!");
		
		
	}
		
}