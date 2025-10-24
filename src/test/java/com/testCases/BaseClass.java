package com.testCases;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.pageObjectModel.InventoryPage;
import com.pageObjectModel.LoginPage;

public class BaseClass {
	public WebDriver driver;
	public LoginPage lp;
	public InventoryPage ip;
	protected ExtentTest test;
	 protected static ExtentReports extent;
	
	
	
	
	@BeforeTest
	public void launch() {
		driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://www.saucedemo.com/");
		
		 lp= new LoginPage(driver);
		 ip=new InventoryPage(driver);
	}

	
	@AfterTest
	public void closeBrowser() {
		driver.close();
	}
	
	@AfterMethod
	public void screenshot() {
		TakesScreenshot sc= (TakesScreenshot) driver;
		File temp= sc.getScreenshotAs(OutputType.FILE);
		File des= new File(System.getProperty("user.dir")+"//Reports//report.png");
		try {
			FileHandler.copy(temp, des);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	


}
