package com.pageObjectModel;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

public class LoginPage {
	private WebDriver driver;
	
	public LoginPage(WebDriver driver) {
		this.driver=driver;
	}
	
	
	
	private By username=By.id("user-name");
	private By password=By.id("password");
	private By login= By.id("login-button");
	
	
	public void testTitle() {
		String title=driver.getTitle();
		Assert.assertTrue(title.contains("Swag r"), "failed");
		System.out.println("testcase passed");
		
	}
	
	public void testURL() {
		String url=driver.getCurrentUrl();
		Assert.assertTrue(url.contains("saucedemo"), "testcase Failed url");
		System.out.println("testUrl is passed");
	}
	
	public void VerifyLogin(String us, String ps) {
		driver.findElement(username).sendKeys(us);
		driver.findElement(password).sendKeys(ps);
		driver.findElement(login).click();
	}
	
	
	

}
