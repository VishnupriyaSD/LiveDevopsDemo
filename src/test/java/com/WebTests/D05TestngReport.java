package com.WebTests;

import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.AfterTest;

public class D05TestngReport {
	WebDriver driver;
	ExtentReports report;
	ExtentTest test;
	
  @Test(priority=1)
  public void loginToOHRM() throws InterruptedException {
	  test= report.createTest("Pass case");
	  
	  	driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[1]/div/div[2]/input")).sendKeys("vrushika");
		driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[2]/div/div[2]/input")).sendKeys("vrushika123");
		driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[3]/button")).sendKeys(Keys.ENTER);
		
		Assert.assertTrue((driver.getCurrentUrl()).contains("dash"));
		
		Thread.sleep(2000);

		driver.findElement(By.xpath("//i[@class='oxd-icon bi-caret-down-fill oxd-userdropdown-icon']")).click();
		driver.findElement(By.partialLinkText("Log")).click();


  } 
  
  @Test(priority=2)
  public void loginToOHRM2() throws InterruptedException {
	  test= report.createTest("fail report");
	  
	  driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[1]/div/div[2]/input")).sendKeys("vrushika");
		driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[2]/div/div[2]/input")).sendKeys("vrushika123");
		driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[3]/button")).sendKeys(Keys.ENTER);
		
	  
	  
  }
  @AfterMethod
  public void afterMethod(ITestResult result) {
	  if(result.getStatus()==ITestResult.SUCCESS) {
		  test.log(Status.PASS, MarkupHelper.createLabel(result.getName(),ExtentColor.GREEN));
	  }
	  else if(result.getStatus()== ITestResult.FAILURE) {
		  test.log(Status.FAIL, MarkupHelper.createLabel(result.getName(), ExtentColor.RED));
		  test.fail(result.getThrowable());
	  }
	  }
  

  @BeforeTest
  public void beforeTest() {
	  ExtentSparkReporter  htmlreport= new ExtentSparkReporter("Reports\\MyTestng.html");
	  ExtentReports report = new ExtentReports();
	  report.attachReporter(htmlreport);
	  
	  report.setSystemInfo("windows", "OS");
	  report.setSystemInfo("Username", "Vishnu");
	  
	  htmlreport.config().setDocumentTitle("Myhtml Report");
	  htmlreport.config().setReportName("Vishnu");
	  htmlreport.config().setTheme(Theme.STANDARD);
	  htmlreport.config().setTimeStampFormat("dd-MMM-yy");
	  
	  driver = new ChromeDriver();
	  driver.manage().window().maximize();
	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

	  driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	}
	  
	  
	  
  

  @AfterTest
  public void afterTest() {
	  report.flush();
	  driver.close();
	 
  }

}
