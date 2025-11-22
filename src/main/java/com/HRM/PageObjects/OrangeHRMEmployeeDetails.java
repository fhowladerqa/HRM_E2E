package com.HRM.PageObjects;



import org.openqa.selenium.WebElement;
import org.openqa.selenium.net.UrlChecker.TimeoutException;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.HRM.Base.BaseClass;
import com.HRM.actiondriver.ActionDriver;

public class OrangeHRMEmployeeDetails extends BaseClass {

	
	@FindBy(xpath = "//span[@class='oxd-text oxd-text--span oxd-main-menu-item--name'][normalize-space()='PIM']")
	WebElement PIM_Btn;
	
	@FindBy(xpath = "//a[normalize-space()='Employee List']")
	WebElement Employee_List;
	
	@FindBy(xpath = "/html[1]/body[1]/div[1]/div[1]/div[2]/div[2]/div[1]/div[2]/div[3]/div[1]/div[2]/div[1]/div[1]/div[9]/div[1]/button[1]/i[1]")
	WebElement Emp_Selection;

	@FindBy(xpath = "//h6[normalize-space()='Personal Details']")
	WebElement PersonalDetailsPage;

	/*
	 * @FindBy(xpath = "//span[text()='Log Out']") WebElement Logout;
	 */

	public OrangeHRMEmployeeDetails() {

		PageFactory.initElements(getDriver(), this);
	}

	public void Emp_Details() throws TimeoutException, Exception {

		ActionDriver action = new ActionDriver();
		staticWait(10);
		action.click(getDriver(), PIM_Btn);
		Thread.sleep(10000);
		action.ExplicitWait(getDriver(), Employee_List);
		action.click(getDriver(), Employee_List);
		staticWait(10);
		//action.fluentWait(getDriver(), Emp_Selection, 10);
		action.click(getDriver(), Emp_Selection);
		staticWait(5);
		action.isDisplayed(getDriver(), PersonalDetailsPage);
		
	}

	
}
