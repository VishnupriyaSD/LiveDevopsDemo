package com.OHRMTestCases;

import org.testng.annotations.Test;

public class OHRMLoginTest extends OHRMBaseClass{
  @Test(priority=1)
  public void URLTest() {
	  lp.TestURL();
  }
  
  @Test(priority=2)
  public void TitleTest() {
	  lp.TestTitle();
  }
  
  @Test(priority=3)
  public void LoginTest() {
	  lp.login("Admin", "admin123");
  }
}
