package com.mqfautomation.leads;

import static org.testng.Assert.fail;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public class BaseClass 
{
	public static WebDriver driver;
	public String baseUrl;
	public boolean acceptNextAlert = true;  private StringBuffer verificationErrors = new StringBuffer();
	public JavascriptExecutor js;

	  @BeforeClass(alwaysRun = true)
	  public void setUp() throws Exception
	  {
	   // System.setProperty("webdriver.chrome.driver","C:\\Selenium\\chromedriver-win64 (1)\\chromedriver-win64\\chromedriver.exe");
	    driver = new ChromeDriver();
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	    js = (JavascriptExecutor) driver;
	  }
	  @AfterClass(alwaysRun = true)
	  public void tearDown() throws Exception 
	  {
	    //driver.quit();
	    String verificationErrorString = verificationErrors.toString();
	    if (!"".equals(verificationErrorString)) 
	    {
	      fail(verificationErrorString);
	    }
	  }

	  private boolean isElementPresent(By by) 
	  {
	    try {
	      driver.findElement(by);
	      return true;
	    } catch (NoSuchElementException e) 
	    {
	      return false;
	    }
	  }

	  private boolean isAlertPresent() 
	  {
	    try {
	      driver.switchTo().alert();
	      return true;
	    } catch (NoAlertPresentException e) {
	      return false;
	    }
	  }

	  private String closeAlertAndGetItsText() 
	  {
	    try 
	    {
	      Alert alert = driver.switchTo().alert();
	      String alertText = alert.getText();
	      if (acceptNextAlert) {
	        alert.accept();
	      } else {
	        alert.dismiss();
	      }
	      return alertText;
	    } finally 
	    {
	      acceptNextAlert = true;
	    }
	  }
	}

