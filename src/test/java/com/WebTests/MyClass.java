package com.WebTests;

import org.testng.annotations.Test;
import org.testng.annotations.DataProvider;

public class MyClass {
  @Test(dataProvider = "demo")
  public void f(Integer n, String s) {
  }

  @DataProvider(indices= {1,3})
  public Object[][] demo() {
    return new Object[][] {
      new Object[] { 1, "vishnu" },
      new Object[] { 2, "priya" },
      new Object[] { 3, "s" },
      new Object[] { 4, "d" },
      new Object[] { 5, "Lachu" },
    };
  }
}
