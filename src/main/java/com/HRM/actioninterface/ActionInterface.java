package com.HRM.actioninterface;



import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public interface ActionInterface {
	
	//Added all user actions abstract methods to achieve Abstraction  
	public void scrollByVisibilityofElements(WebDriver driver, WebElement ele);
	public void TextTypewithExecutor(WebDriver driver, WebElement ele, String value);
	public void click(WebDriver ldriver, WebElement locatorname);
	public boolean findElement(WebDriver ldriver, WebElement ele);
	public boolean isDisplayed(WebDriver ldriver, WebElement ele);
	public boolean isSelected(WebDriver ldriver, WebElement ele);
	public boolean isEnabled(WebDriver ldriver, WebElement ele);
	public boolean type(WebElement ele, String text);
	public boolean clearText_Input(WebDriver ldriver, WebElement locatorname);
	public boolean selectByIndex(WebElement element, int index);
	public boolean selectByVisibleText(String visibletext, WebElement ele);
	public boolean selectBySendKeys(WebElement ele, String value);
	public boolean selectBySendKeysRobot(WebDriver ldriver, WebElement ele, String value);
	public boolean JSClick(WebDriver driver, WebElement ele);
	public boolean ActionsClick(WebDriver driver, WebElement ele);
	public boolean mouseHoverByJavaScript(WebElement locator);
	public boolean ImplicitWait(int i);
	public boolean fluentWait(WebDriver driver, WebElement element, int timeOut);
	public boolean ExplicitWait(WebDriver driver, WebElement element);


}
