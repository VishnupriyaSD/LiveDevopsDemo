package com.OHRMTestCases;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

import com.OHRMPOM.AdminPage;
import com.OHRMPOM.LoginPage;

public class OHRMBaseClass {
	public WebDriver driver;
	public LoginPage lp;
	public AdminPage at;
	
	@BeforeTest
	public void launchBrowser() {
		driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		 lp= new LoginPage(driver);
		 at= new AdminPage(driver);
		
		
	}
	
	@AfterTest
	public void closeBrowser() {
		driver.close();
		
	}

}
