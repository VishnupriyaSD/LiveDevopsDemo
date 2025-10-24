package com.OHRMPOM;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AdminPage {
	
	private WebDriver driver;
	
	public AdminPage(WebDriver driver) {
		this.driver=driver;
	}
	
	private By dropdown= By.xpath("//*[@id=\"app\"]/div[1]/div[1]/header/div[1]/div[3]/ul/li/span/i");
	private By logout=By.xpath("//*[@id=\"app\"]/div[1]/div[1]/header/div[1]/div[3]/ul/li/ul/li[4]/a");
	
	
	public void dropdownpom() {
		driver.findElement(dropdown).click();
		
	}
	
	public void logoutpom() {
		driver.findElement(logout).click();
	}

}
