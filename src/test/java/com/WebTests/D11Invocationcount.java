package com.WebTests;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
@Listeners(com.WebTests.OHRM_Listner.class)
public class D11Invocationcount {
	
	
	@Test(invocationCount=10)
	public void test() {
		System.out.println("Welcome");
	}

}
