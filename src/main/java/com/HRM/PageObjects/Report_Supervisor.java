package com.HRM.PageObjects;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.net.UrlChecker.TimeoutException;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.HRM.Base.BaseClass;
import com.HRM.actiondriver.ActionDriver;

public class Report_Supervisor extends BaseClass {
	
	@FindBy(xpath = "//span[normalize-space()='My Info']")
	WebElement My_Info;

	@FindBy(xpath = "//a[normalize-space()='Report-to']")
	WebElement Report_To_btn;
	
	@FindBy(xpath = "//h6[normalize-space()='Report to']")
	WebElement Report_To_Disp;
	
	@FindBy(xpath = "//h6[normalize-space()='Assigned Subordinates']")
	WebElement Assig_subr;
	
	@FindBy(xpath = "//div[contains(text(),'Sara Tencrady')]")
	WebElement Supr_Disp;
	
	@FindBy(xpath = "//h6[normalize-space()='Attachments']")
	WebElement Attachemnt_Disp;
	
	public Report_Supervisor() {
		
		PageFactory.initElements(getDriver(), this);
	}
	
	public void Report_To_SupvsR() throws TimeoutException, InterruptedException {
		
		ActionDriver action = new ActionDriver();
		action.ExplicitWait(getDriver(), My_Info);
		action.click(getDriver(), My_Info);
		staticWait(5);
		action.click(getDriver(), Report_To_btn);
	}
	
	public void Supvsr_Disp() throws TimeoutException, InterruptedException {
		
	
			ActionDriver action = new ActionDriver();
			staticWait(15);
			action.isDisplayed(getDriver(), Report_To_Disp);
			
			action.fluentWait(getDriver(), Assig_subr, 10);
			action.isDisplayed(getDriver(), Assig_subr);
			
			staticWait(5);
			action.ExplicitWait(getDriver(), Supr_Disp);
			staticWait(5);
			action.isDisplayed(getDriver(), Attachemnt_Disp);
			
		
	}
}
