package com.WebTests;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class OHRM_Listner implements ITestListener{
	WebDriver driver;
	
	public void onStart(ITestContext result)
	{
		System.out.println("Test stated!!!");
	}
	public void onFinish(ITestContext result)
	{
		System.out.println("Test Ends!!!");
	}
	public void onTestFailure(ITestResult result)
	{
		System.out.println(result.getName() + ": Fail");
		File ss = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		try {
			FileHandler.copy(ss, new File("Screenshots\\MySS2.jpeg"));
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println("Screenshot captured!!!");
	}
	public void onTestSkipped(ITestResult result)
	{
		System.out.println(result.getName() + ": Skipped!!!");
	}
	public void onTestStart(ITestResult result)
	{
		System.out.println("Test case started!!!");
	}
	public void onTestSuccess(ITestResult result)
	{
		System.out.println(result.getName() + ": Passed!!!");
	}
	public void onTestFailedButWithinSuccessPercentage(ITestResult result)
	{
		
	}
	public void onTestFailedWithTimeout(ITestResult result)
	{
		
	}
}


