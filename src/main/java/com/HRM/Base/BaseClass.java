 package com.HRM.Base;




import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;

import org.apache.logging.log4j.Logger;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
//import org.testng.annotations.BeforeTest;
//import org.testng.annotations.Listeners;
//import org.testng.annotations.Listeners;
import org.testng.annotations.Parameters;
import org.testng.asserts.SoftAssert;

import com.HRM.Utility.ExtentManager;
import com.HRM.Utility.LoggerManager;
//import com.HRM.actiondriver.Action;
import com.HRM.actiondriver.ActionDriver;


public class BaseClass {
	private static Properties prop;
	protected static ThreadLocal<WebDriver> driver = new ThreadLocal<>();
	private static ThreadLocal<ActionDriver> actionDriver = new ThreadLocal<>();
	public static final Logger Logger = LoggerManager.getLogger(BaseClass.class);
	protected ThreadLocal<SoftAssert> softAssert = ThreadLocal.withInitial(SoftAssert::new);
	
	// Getter method for soft assert
	public SoftAssert getSoftAssert() {
		return softAssert.get();
		
	}
	
	public static WebDriver getDriver1() {
		// Get Driver from threadLocalmap
		return driver.get();
	}

	@BeforeSuite(groups = {"Smoke","Regression","Sanity"})
	public void loadConfig() {
		
		try { 
			prop = new Properties();
			System.out.println("super constructor invoked");
			FileInputStream ip = new FileInputStream(System.getProperty("user.dir") + "\\Configuration\\config.properties");
			try {
				prop.load(ip);
				Logger.info("config.properties file loaded");
			} catch (IOException e) {
				
				e.printStackTrace();
			}
			System.out.println("driver: " + driver);
		
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (@SuppressWarnings("hiding") IOException e) {
			e.printStackTrace();
		}
		
		///Start the Extent Report
		ExtentManager.getReporter();
	}
	
	

	@Parameters({"browser","URL"})
	public <Action> void launchApp(String browsername, String url) {

		// String browsername = prop.getProperty("browser");
		if (browsername.equalsIgnoreCase("Chrome")) {
			
			// Set Browser to ThreadLocalMap
			driver.set(new ChromeDriver());
			Logger.info("ChromeDriver Initialized");
			ExtentManager.registerDriver(getDriver1());
		} else if (browsername.equalsIgnoreCase("FireFox")) {
			//WebDriverManager.firefoxdriver().setup();
			// Set Browser to ThreadLocalMap
			driver.set(new FirefoxDriver());
			Logger.info("FirefoxDriver Initialized");
			ExtentManager.registerDriver(getDriver1());
		} else if (browsername.equalsIgnoreCase("Edge")) {
			//WebDriverManager.edgedriver().setup();
			// Set Browser to ThreadLocalMap
			driver.set(new EdgeDriver());
			Logger.info("EdgeDriver Initialized");
			ExtentManager.registerDriver(getDriver1());
		}
		
		getDriver().manage().window().maximize();
		
		//action.ImplicitWait(20);
		
		getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		getDriver().get(url);

		
		 
		
	}
	
	@BeforeMethod
	@Parameters({"browser", "URL"})
	public synchronized void setup(String browser, String url) throws IOException {
		System.out.println("Setting up WebDriver for:" + this.getClass().getSimpleName());
		launchApp(browser, url);
		configureBrowser();
		staticWait(2);
		// Sample logger message
		Logger.info("This is an info message");
		Logger.trace("This is a Trace message");
		Logger.error("This is a error message");
		Logger.debug("This is a debug message");
		Logger.fatal("This is a fatal message");
		Logger.warn("This is a warm message");

		
		actionDriver.set(new ActionDriver());
		Logger.info("ActionDriver initlialized for thread: " + Thread.currentThread().getId());

	}
	
		private void configureBrowser() {
		// Implicit Wait
		int implicitWait = Integer.parseInt(prop.getProperty("implicitWait"));
		//boolean seleniumGrid = Boolean.parseBoolean(System.getProperty("seleniumGrid", prop.getProperty("seleniumGrid")));
		getDriver1().manage().timeouts().implicitlyWait(Duration.ofSeconds(implicitWait));

		// maximize the browser
		getDriver1().manage().window().maximize();
		
		}
	
	@AfterSuite(groups = {"Smoke", "Regression","Sanity"})
	@AfterMethod
	public synchronized void tearDown() {
		if (getDriver1() != null) {
			try {
				getDriver1().quit();
			} catch (Exception e) {
				System.out.println("unable to quit the driver:" + e.getMessage());
			}
		}
		Logger.info("WebDriver instance is closed.");
		driver.remove();
		actionDriver.remove();
		// driver = null;
		// actionDriver = null;
		// ExtentManager.endTest(); --This has been implemented in TestListener
	}
	
	// Getter Method for WebDriver
		public static WebDriver getDriver() {

			if (driver.get() == null) {
				System.out.println("WebDriver is not initialized");
				throw new IllegalStateException("WebDriver is not initialized");
			}
			return driver.get();

		}

		// Getter Method for ActionDriver
		public static ActionDriver getActionDriver() {

			if (actionDriver.get() == null) {
				System.out.println("ActionDriver is not initialized");
				throw new IllegalStateException("ActionDriver is not initialized");
			}
			return actionDriver.get();

		}

		// Getter method for prop
		public static Properties getProp() {
			try {
				return prop;
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			return prop;
		}

		// Driver setter method
		@SuppressWarnings("static-access")
		public void setDriver(ThreadLocal<WebDriver> driver) {
			this.driver = driver;
		}

		// Static wait for pause
		public void staticWait(int seconds) {
			LockSupport.parkNanos(TimeUnit.SECONDS.toNanos(seconds));
		}

	
		
	
		  
		 
		 
}
	
	

		
	
