package com.WebTests;

import org.testng.annotations.Test;

public class D12DataProviderDemo {
	
	@Test(dataProvider="demo", dataProviderClass=com.WebTests.MyClass.class)
	public void data(int i, String s) {
		System.out.println(i + "--->" + s);
	}

}
