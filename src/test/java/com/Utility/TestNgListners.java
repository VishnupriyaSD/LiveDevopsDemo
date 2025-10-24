package com.Utility;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.reporters.Files;

public class TestNgListners implements ITestListener{
	String filePath = System.getProperty("user.dir") + "/screenshots/test.png";
	WebDriver driver;
	public void onStart(ITestContext result)
	{
		System.out.println("Test stated!!!"+result.getName());
	}
	public void onFinish(ITestContext result)
	{
		System.out.println("Test Ends!!!"+ result.getName());
	}
	public void onTestFailure(ITestResult result){
		
			System.out.println("testcase Failed");
	}
	
	
	public void onTestSkipped(ITestResult result)
	{
		System.out.println("Test Skipped!!!"+ result.getName());
	}
	public void onTestStart(ITestResult result)
	{
		
	}
	public void onTestSuccess(ITestResult result)
	{
		
	}
	public void onTestFailedButWithinSuccessPercentage(ITestResult result)
	{
		
	}
	public void onTestFailedWithTimeout(ITestResult result)
	{
		
	}

}
