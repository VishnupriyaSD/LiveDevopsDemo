package com.OHRMTestCases;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class OHRMAdminTest extends OHRMBaseClass {
	
	//public WebDriver driver;
	
	@BeforeTest
	public void LoginTest() {
		lp.login("Admin", "admin123");
	}
	
  @Test(priority=1)
  public void testdropdown() {
	  at.dropdownpom();
  }
  
  @Test(priority=2)
  public void testlogout() {
	  at.logoutpom();
  }
}
