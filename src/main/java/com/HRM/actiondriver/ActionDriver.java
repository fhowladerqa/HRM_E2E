package com.HRM.actiondriver;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;

import java.time.Duration;


import org.openqa.selenium.JavascriptExecutor;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.HRM.Base.BaseClass;
import com.HRM.Utility.ExtentManager;
import com.HRM.actioninterface.ActionInterface;
import org.apache.logging.log4j.Logger;


public class ActionDriver extends BaseClass implements ActionInterface {
	
	public static final Logger logger = BaseClass.Logger;

	@SuppressWarnings("unused")
	private static final long TIMEOUT = 0;

	@Override
	public void scrollByVisibilityofElements(WebDriver driver, WebElement ele) {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView();", ele);
		ExtentManager.logStep("Scrolled visibility for elements!");
		Logger.info("Applicaton page is scrolled down");
	}
	
	@Override
	public void TextTypewithExecutor(WebDriver driver, WebElement ele, String value) {
		JavascriptExecutor jse = (JavascriptExecutor)driver;
		jse.executeScript("arguments[0].value='"+ value +"';", ele);
		Logger.info("Text value is filled in with JavaScriptExecutor");
		ExtentManager.logStep("Text value is filled in with JavaScriptExecutor");
	}

	@Override
	public void click(WebDriver ldriver, WebElement locatorname) {

		Actions act = new Actions(ldriver);
		act.moveToElement(locatorname).click().build().perform();
		Logger.info("Button is clicked using moveToElement");
		ExtentManager.logStep("Button is clicked using moveToElement");
	}

	@Override
	public boolean findElement(WebDriver ldriver, WebElement ele) {
		boolean flag = false;
		try {
			ele.isDisplayed();
			
			flag = true;
		} catch (Exception e) {
			flag = false;
		} finally {
			if (flag) {
				Logger.info("Successfully Found element at");
				ExtentManager.logStep("Successfully Found element at");
			} else {
				Logger.error("Unable to find Locate Element");
				ExtentManager.logStep("Unable to find Locate Element");
			}
		}
		return flag;
	}

	@Override
	public boolean isDisplayed(WebDriver ldriver, WebElement ele) {
		boolean flag = false;
		flag = findElement(ldriver, ele);
		if (flag) {
			flag = ele.isDisplayed();
			if (flag) {
				Logger.info("The element is displayed");
			} else {
				Logger.error("The element is not displayed");
			}
		} else {
			Logger.fatal("Not displayed");
		}
		return flag;
	}

	@Override
	public boolean isSelected(WebDriver ldriver, WebElement ele) {
		boolean flag = false;
		flag = findElement(ldriver, ele);
		if (flag) {
			flag = ele.isSelected();
			if (flag) {
				Logger.info("The element is selected");
			} else {
				Logger.error("Not selected");
			}
		} else {
			Logger.fatal("Not selected");
		}
		return flag;
	}
	
	@Override
	public boolean isEnabled(WebDriver ldriver, WebElement ele) {
		boolean flag = false;
		flag = findElement(ldriver, ele);
		if (flag) {
			flag = ele.isEnabled();
			if (flag) {
				Logger.info("The element is Enabled");
			} else {
				Logger.info("The element is not Enabled");
			}
		} else {
			Logger.error("Not Enabled");
		}
		return flag;
	}

	@Override
	public boolean type(WebElement ele, String text) {
		boolean flag = false;
		try {
			flag = ele.isDisplayed();
			ele.clear();
			ele.sendKeys(text);
			flag = true;
		} catch (Exception e) {
			Logger.error("Locator Not found");
			flag = false;
		} finally {
			if (flag) {
				Logger.info("Successfully entered value");
			} else {
				Logger.fatal("Unable to enter value");
			}
		}
		return flag;
	}
	
	@Override
	public boolean clearText_Input(WebDriver ldriver, WebElement locatorname) {
		
		  Robot r = null;
		try {
			r = new Robot();
		} catch (AWTException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} r.keyPress(KeyEvent.VK_CONTROL);
		  r.keyPress(KeyEvent.VK_A); r.keyPress(KeyEvent.VK_DELETE);
		  
		  r.keyRelease(KeyEvent.VK_CONTROL); r.keyRelease(KeyEvent.VK_A);
		  r.keyRelease(KeyEvent.VK_DELETE);
		  Logger.info("Successfully cleared a value with a Robot Class implementation");
		 
		//locatorname.sendKeys(Keys.CONTROL,"a",Keys.DELETE);
		
		return true;
	}
	
	@Override
	public boolean selectByIndex(WebElement element, int index) {
		boolean flag = false;
		try {
			Select s = new Select(element);
			s.selectByIndex(index);
			flag = true;
			return true;
		} catch (Exception e) {
			return false;
		} finally {
			if (flag) {
				Logger.info("Option selected by Index");
			} else {
				Logger.error("Option Not selected by Index");
			}
		}
	}

	@Override
	public boolean selectByVisibleText(String visibletext, WebElement ele)  {
		boolean flag = false;
		try {
			Select s = new Select(ele);
			s.selectByVisibleText(visibletext);
			flag = true;
			return true;
		} catch (Exception e) {
			return false;
		} finally {
			if (flag) {
				Logger.info("Visible Text selected by Index");
			} else {
				Logger.error("Visible Not selected by Index");
			}
		}
	}

	@Override
	public boolean selectBySendKeys(WebElement ele, String value) {
		boolean flag = false;
		try {
			ele.sendKeys(value);
			flag = true;
			return true;
		} catch (Exception e) {

			return false;
		} finally {
			if (flag) {
				Logger.info("Select value from the dropdown");
			} else {
				Logger.info("Not Selected value from the dropdown");
				// throw new ElementNotFoundException("", "", "")
			}
		}
	}
	
	@Override
	public boolean selectBySendKeysRobot(WebDriver ldriver, WebElement ele, String value) {
		boolean flag = false;
		try {
			Actions act = new Actions(ldriver);
			act.sendKeys(ele, value).build().perform();
			flag = true;
			return true;
		} catch (Exception e) {

			return false;
		} finally {
			if (flag) {
				Logger.info("Select Action keys entered!!");
			} else {
				Logger.error("Select Action keys not entered!!");
				// throw new ElementNotFoundException("", "", "")
			}
		}
	}
	
	@Override
	public boolean JSClick(WebDriver driver, WebElement ele) {
		boolean flag = false;
		JavascriptExecutor executor = (JavascriptExecutor) driver;
		executor.executeScript("arguments[0].click();", ele);

		flag = true;

		if (flag) {
			Logger.info("Click Action is performed");
		} else if (!flag) {
			Logger.info("Click Action is Not performed");
		}

		return flag;
	}
	
	@Override
	public boolean ActionsClick(WebDriver driver, WebElement ele) {
		boolean flag = false;
		try {
			Actions act = new Actions(driver);
			//act.doubleClick(ele).build().perform();
			act.click(ele).build().perform();
			flag = true;
			return true;
		} catch (Exception e) {

			return false;
		} finally {
			if (flag) {
				Logger.info("Select Actions is Clicked!!");
			} else {
				Logger.info("Select Actions is not Clicked!!");
				// throw new ElementNotFoundException("", "", "")
			}
		}
	}

	@Override
	public boolean mouseHoverByJavaScript(WebElement locator) {
		boolean flag = false;
		try {
			WebElement mo = locator;
			String javaScript = "var ecobj = document.createEvent('MouseEvents');evObj.initEvent('mouseover', \r\n"
					+ "evobj.initMouseEvent(\"mouseover\",true,false,window;}\""
					+ "true, false); arguments[0].dispatchEvent(evObj);} " + "arguments[0].dispatchEvent(evobj);";

			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript(javaScript, mo);
			flag = true;
			return true;
		}

		catch (Exception e) {

			return false;
		} finally {
			if (flag) {
				Logger.info("MouseOver Action is performed");
			} else {
				Logger.error("MouseOver Action is Not performed");
			}
		}

	}

	@Override
	public boolean ExplicitWait(WebDriver driver, WebElement element) {
		
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
			element = wait.until(ExpectedConditions.visibilityOf(element));
			element.click();
			Logger.info("Explicit wait is performed!");
			return true;
	}
			
	@Override	
	public boolean ImplicitWait(int i) {
		boolean flag = false;
		try {
			//int mo = i;
			getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
			flag = true;
			return true;
		} catch (Exception e) {

			return false;
		} finally {
			if (flag) {
				Logger.info("Implicit Wait is performed before launching the application or navigating to the next page!");
			} else {
				Logger.error("Implicit wait is not performed!");
			}
		}
	}
	@Override
	public boolean fluentWait(WebDriver driver, WebElement element, int timeOut) {
		
		Wait<WebDriver> wait = null;
		try {
			wait = new FluentWait<WebDriver>((WebDriver) driver)
					.withTimeout(Duration.ofSeconds(20))
					.pollingEvery(Duration.ofSeconds(2))
					.ignoring(Exception.class);
			wait.until(ExpectedConditions.visibilityOf(element));
			element.click();
		} catch(Exception e) {
		
			Logger.info("Fluent Wait is performed");
			//ExtentManager.logStep)
		}
		;
		return true;
	}
	
	

	
	 
}
		
	

