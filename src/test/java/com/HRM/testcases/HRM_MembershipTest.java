package com.HRM.testcases;



import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;


import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.HRM.Base.BaseClass;

import com.HRM.PageObjects.HRMValidPage;
import com.HRM.PageObjects.HRM_Membership;
import com.HRM.Utility.ExcelLibraryData;
import com.HRM.Utility.ExtentManager;



public class HRM_MembershipTest extends BaseClass {
	
	private HRM_Membership newMember;
	private HRMValidPage logout;
	
	

	@Parameters({ "browser", "URL" })
	@BeforeMethod(groups = {"Regression","Sanity"})
	public void setup(String browser, String url) {
		launchApp(browser, url);
		newMember = new HRM_Membership ();
		logout = new HRMValidPage();

	}
	
	@AfterMethod(groups = {"Regression","Sanity"})
	public void teardown() {
		getDriver().quit();
	}

	
	//@Ignore
	@Test(groups = {"Regression","Sanity"},dataProviderClass = ExcelLibraryData.class, dataProvider = "bvttest")
	public void HRM_Membership(String uname, String pswd, String mem_name, String paid_by, String Subs_Amt, String curr, String com_date, String Ren_date) throws Throwable {

		Logger.info("Browser is opening and navigates to OrangeHRMPage");
		//newMember = new HRM_Membership ();
		//logout = new HRMValidPage();
		Logger.info("Valid Credentials are entered on page!!");
		newMember.New_Member(uname, pswd, mem_name, paid_by, Subs_Amt, curr, com_date, Ren_date);
		ExtentManager.logStep("Membership page is displayed on page.");
		Logger.info("Membership page is being displayed!!");
		ExtentManager.logStep("New Membership is added in HRM Membership page");
		Logger.info("New Membership is added in HRM Membership page");
		newMember.UploadFile();
		ExtentManager.logStep("New file is uploaded for an existing HRM employee!");
		Logger.info("File is upload for an existing HRM employee!");
		newMember.Delete();
		ExtentManager.logStep("The Files are deleted into an existing employee's application!");
		Logger.info("The Files are deleted into an existing employee's application!");
		logout.Logout();
		ExtentManager.logStep("Logged out Successfully!");
		
}
	}