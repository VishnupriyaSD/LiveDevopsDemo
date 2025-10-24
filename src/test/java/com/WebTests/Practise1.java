package com.WebTests;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class Practise1 {
	WebDriver driver;
	ExtentReports report;
	ExtentTest test;
	
	  @Test(priority=1)
	  public void login() throws InterruptedException {
		  test = report.createTest("Pass case");
		 
		  driver.findElement(By.xpath("/html/body/div/div[1]/div/div[1]/div/div[2]/div[2]/form/div[1]/div/div[2]/input")).sendKeys("Admin");
		  driver.findElement(By.xpath("/html/body/div/div[1]/div/div[1]/div/div[2]/div[2]/form/div[2]/div/div[2]/input")).sendKeys("admin123");
		  driver.findElement(By.xpath("/html/body/div/div[1]/div/div[1]/div/div[2]/div[2]/form/div[3]/button")).submit();
		  
		  Assert.assertTrue(driver.getCurrentUrl().contains("dashboard"));
		  
		  driver.findElement(By.xpath("/html/body/div/div[1]/div[1]/header/div[1]/div[3]/ul/li/span/i")).click();
		  driver.findElement(By.xpath("/html/body/div/div[1]/div[1]/header/div[1]/div[3]/ul/li/ul/li[4]/a")).click();
		  
		  Thread.sleep(2000);
		  
		  test.log(Status.PASS, MarkupHelper.createLabel("Google Title: Pass", ExtentColor.GREEN));
		  
	  }
	  
	  @Test(priority=2)
	  public void invalidlogin() throws InterruptedException, IOException {
		  test = report.createTest("Fail case");
		  driver.findElement(By.xpath("/html/body/div/div[1]/div/div[1]/div/div[2]/div[2]/form/div[1]/div/div[2]/input")).sendKeys("vishnu");
		  driver.findElement(By.xpath("/html/body/div/div[1]/div/div[1]/div/div[2]/div[2]/form/div[2]/div/div[2]/input")).sendKeys("admin123");
		  driver.findElement(By.xpath("/html/body/div/div[1]/div/div[1]/div/div[2]/div[2]/form/div[3]/button")).submit();
		  
		  Thread.sleep(2000);
		 if(driver.getCurrentUrl().contains("dashboard") != true) {
				File ss = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
				FileHandler.copy(ss, new File("ScreenShot\\MySS4.jpeg"));
				System.out.println("Screenshot captured!!!");
		 }
		  
		  Thread.sleep(2000);
		  
		  test.log(Status.FAIL, MarkupHelper.createLabel("Google Search: Fail", ExtentColor.RED));
		  
	  }
	  
	  
		@BeforeTest
		  public void beforeTest() throws IOException {
			ExtentSparkReporter htmlReport = new ExtentSparkReporter("Reports\\MySimpleReport1.html");
			//The file that will store the report
			ExtentReports report = new ExtentReports();
			//This object represents the report
			report.attachReporter(htmlReport);
			//Store the report in the html file
			ExtentTest test;
			
			//Adding Environment details
			report.setSystemInfo("Machine Name", "Dell");
			report.setSystemInfo("OS", "Windows 10");
			report.setSystemInfo("User Name", "Neelima");
			report.setSystemInfo("Browser", "Chrome");
			report.setSystemInfo("RAM", "16 GB");
			
			driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
			driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		}
		  @AfterTest
		  public void afterTest() throws IOException {
			 report.flush();
			  driver.close();
			
			
		  }}


