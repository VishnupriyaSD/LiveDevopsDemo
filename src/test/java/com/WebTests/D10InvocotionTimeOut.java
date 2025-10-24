package com.WebTests;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;


@Listeners(com.WebTests.OHRM_Listner.class)
public class D10InvocotionTimeOut {
	
	
	@Test(invocationTimeOut =3000)
	public void login() throws InterruptedException {
		System.out.println("Test Started");
		Thread.sleep(20);
		System.out.println("test Ends");
		Assert.assertTrue(true);
	}

}
