package com.HRM.listeners;


import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.HRM.Base.BaseClass;
import com.HRM.Utility.ExtentManager;




public class TestListener extends BaseClass implements ITestListener {

	///Triggered when a test execution starts
	@Override
	public void onTestStart(ITestResult result) {
		String testName = result.getMethod().getMethodName();
		//Start logging in Extent Reports
		ExtentManager.startTest(testName);
		ExtentManager.logStep("Test started: "+testName);
	}

	///Triggered when a test succeds
	@Override
	public void onTestSuccess(ITestResult result) {
		String testName = result.getMethod().getMethodName();
		ExtentManager.logStepWithScreenshot(getDriver(), "Test Passed Successfully!", "Test End: " + testName + " - ✓ Test Passed");
	}

	///Triggered when a test fails
	@Override
	public void onTestFailure(ITestResult result) {
		String testName = result.getMethod().getMethodName();
		String failureMessage = result.getThrowable().getMessage();
		ExtentManager.logStep(failureMessage);
		ExtentManager.logFailure(getDriver(), "Test Failed!", "Test End: " + testName + " - ❌ Test Failed");
	}

	///Trigggered when a test skips
	@Override
	public void onTestSkipped(ITestResult result) {
		String testName = result.getMethod().getMethodName();
		ExtentManager.logSkip("Test is skipped: "+ testName);
		
	}
	
	///Trigger when a suite starts
	@Override
	public void onStart(ITestContext context) {
		//Initialize Extent Reports
		ExtentManager.getReporter();
	}

	///Triggered when the suite ends
	@Override
	public void onFinish(ITestContext context) {
		//Flush the Extent Report
		ExtentManager.endTest();
	}
	
	

	
	

}
