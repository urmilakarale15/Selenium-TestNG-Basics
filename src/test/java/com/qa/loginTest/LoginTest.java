package com.qa.loginTest;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.qa.base.BasePage;
import com.qa.page.LoginPage;

public class LoginTest extends BasePage {
	LoginPage login;
	
	
	
	@Test
	public void validLoginTest() throws InterruptedException {
		test= extent.createTest("Valid Login Test");
		setUp();
		login= new LoginPage(driver);
		login.validateLogin("standard_user", "secret_sauce");
		Thread.sleep(2000);
		Assert.assertTrue(driver.getCurrentUrl().contains("inventory"));
		System.out.println("Current url match expected url");
		
	}
	
	@Test
	public void invalidLoginTest() throws InterruptedException {
		test = extent.createTest("invalid Login Test");
		setUp();
		login= new LoginPage(driver);
		login.validateLogin("wrong", "wrong");
		Thread.sleep(2000);
		Assert.assertTrue(driver.findElement(By.xpath("//div[@class='error-message-container error']")).isDisplayed());
		System.out.println("Current url doesnt match expected url");
	}
	


}

