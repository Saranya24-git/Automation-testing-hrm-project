package base;

import java.lang.reflect.Method;
import java.time.Duration;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import config.ConfigReader;

public class BaseTest
{	
	protected WebDriver driver;   
	
	protected static final Logger logger =
	        LogManager.getLogger(BaseTest.class);
	
	 @BeforeMethod(alwaysRun=true)
 	public void Setup(Method method)
 	{

		    logger.info("================================");

		    logger.info(
		        "TEST STARTED: {}",
		        method.getName()
		    );

		    logger.info(
		        "THREAD NAME: {} | THREAD ID: {}",
		        Thread.currentThread().getName(),
		        Thread.currentThread().getId()
		    );
		 
		 String browser = System.getProperty("browser");
		 
		 if (browser == null || browser.isBlank()) {
			    browser = ConfigReader.get("browser");
			}
		 
		 String headlessValue = System.getProperty("headless");

		 if (headlessValue == null) {
		     headlessValue = ConfigReader.get("headless");
		 }
		 
		 boolean headless =Boolean.parseBoolean(headlessValue);
		 
		 logger.info("Resolved browser: {}", browser);
		 logger.info("Headless system property: {}", System.getProperty("headless"));
		 logger.info("Resolved headless value: {}", headless);
		 
		 DriverFactory.createDriver(browser, headless);		 
		 
		 driver = DriverFactory.getDriver();
		 
		 if (driver == null) {
		        throw new IllegalStateException(
		            "DriverFactory returned null WebDriver"
		        );
		 }
		 
		 logger.info("WebDriver created: {}", driver);
		 
		 driver.manage().timeouts().implicitlyWait(Duration.ZERO);
		
		 String url = ConfigReader.get("url");
		 logger.info("Navigating to URL: {}", url);
		 driver.get(url);	
		 logger.info(
			        "Navigation completed. Current URL: {}",
			        driver.getCurrentUrl()
			    );
		 logger.info("Page title: {}", driver.getTitle());

		 logger.info(
		     "Document ready state: {}",
		     ((JavascriptExecutor) driver)
		         .executeScript("return document.readyState")
		 );
		 new WebDriverWait(driver, Duration.ofSeconds(30))
	        .until(
	            ExpectedConditions.visibilityOfElementLocated(
	                By.name("username")
	            )
	        );

	    logger.info(
	        "LOGIN PAGE READY: {}",
	        method.getName()
	    ); 
		 
 	}
	 
	 @AfterMethod(alwaysRun=true)
     public void tearDown() {

		 logger.info(
		            "Ending test: {} | Thread: {}",
		            getClass().getSimpleName(),
		            Thread.currentThread().getId());
		 try {
		        DriverFactory.quitDriver();
		    }
		    finally {
		        driver = null;
		    }
     }

}