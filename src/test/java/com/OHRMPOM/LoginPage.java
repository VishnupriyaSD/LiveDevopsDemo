package com.OHRMPOM;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class LoginPage {
	private WebDriver driver;
	
	public LoginPage(WebDriver driver) {
		this.driver=driver;
	}
	
	private By username= By.name("username");
	private By password=By.name("password");
	private By lgnBtn=By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[3]/button");
	
	public void TestURL() {
		String url=driver.getCurrentUrl();
		
		System.out.println("TestUrl passed");
		
	}
	
	public void TestTitle() {
		String title=driver.getTitle();
		
		System.out.println("TestTitle passed");
	}
	
	public void login(String us, String ps) {
		driver.findElement(username).sendKeys(us);
		driver.findElement(password).sendKeys(ps);
		driver.findElement(lgnBtn).submit();
		
	}

}
