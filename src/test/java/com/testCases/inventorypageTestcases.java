package com.testCases;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(com.Utility.TestNgListners.class)
public class inventorypageTestcases extends BaseClass{
	
	@BeforeClass
	public void loginpag() {
		lp.VerifyLogin("standard_user", "secret_sauce");
	}
  @Test(priority=1)
  public void productList() {
	  ip.verifycountOfproducts();
	  
  }
  
  @Test(priority=2)
  public void addproduct() {
	  ip.addProductToCart();
	  
  }
  
  @Test(priority=3)
  public void CartPage() {
	  ip.launchcartPage();
	  
  }
}
