package com.qa.base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.model.Test;
import com.qa.utility.ExtentManager;

public class BasePage {
	  
	protected ExtentTest test;
	protected ExtentReports extent;
	public WebDriver driver;
	
	@BeforeSuite
	public void setupReport() {
		extent = ExtentManager.getInstance();	
	}
	
//	@BeforeMethod
	public void setUp() throws InterruptedException {
		
		driver = new ChromeDriver();
		driver.get("https://www.saucedemo.com");
		driver.manage().window().maximize();
		Thread.sleep(2000);
	
	}
	
	@AfterMethod
	public void tearDown(ITestResult result) {
		if(result.getStatus()==ITestResult.FAILURE) {
			String screenshotPath = com.qa.utility.ScreenShotUtils.takeScreenShot(driver,result.getName());
			test.fail("test failed").addScreenCaptureFromPath(screenshotPath);	
		}
		else if(result.getStatus()== ITestResult.SUCCESS) {
			test.pass("Test Passed");
		}
		driver.quit();
			
	}
	
	@AfterSuite
    public void flushReport() {
        extent.flush();
    }

}
