package com.testCases;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(com.Utility.TestNgListners.class)

public class loginPageTestcases extends BaseClass {
	
  @Test
  public void TestTitleTest() {
	  lp.testTitle();
	  
	  
  }
  
  @Test
  public void TestUrl() {
	  lp.testURL();
  }
  
  @Test
  public void Testlogin() {
	  lp.VerifyLogin("standard_user", "secret_sauce");
  }
}
