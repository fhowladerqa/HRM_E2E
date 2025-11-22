package com.HRM.PageObjects;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.net.UrlChecker.TimeoutException;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.HRM.Base.BaseClass;
import com.HRM.actiondriver.ActionDriver;

public class HRMJobHistory extends BaseClass {

	@FindBy(xpath = "//span[normalize-space()='My Info']")
	WebElement MyInfo;

	@FindBy(xpath = "//a[normalize-space()='Job']")
	WebElement Job;

	@FindBy(xpath = "//h6[normalize-space()='Job Details']")
	WebElement Job_Details;
	
	@FindBy(xpath = "//span[@class='oxd-switch-input oxd-switch-input--active --label-right']")
	WebElement Label_Right;

	

	

	public HRMJobHistory() {

		PageFactory.initElements(getDriver(), this);
	}

	public void VerJobHistory() throws InterruptedException, TimeoutException {

		ActionDriver action = new ActionDriver();
		action.ImplicitWait(5000);
		ActionDriver action2 = new ActionDriver();
		action2.click(getDriver(), MyInfo);
		Thread.sleep(3000);
		ActionDriver action3 = new ActionDriver();
		action3.click(getDriver(), Job);
		

	}

	public boolean VerifyJobhistory() throws Exception {

		ActionDriver action = new ActionDriver();
		action.fluentWait(getDriver(), Job_Details, 20);
		return action.isDisplayed(getDriver(), Job_Details);
	}

	
}
