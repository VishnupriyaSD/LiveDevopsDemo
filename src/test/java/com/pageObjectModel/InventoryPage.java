package com.pageObjectModel;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class InventoryPage {
	
	private WebDriver driver;
	
	public InventoryPage(WebDriver driver){
		this.driver=driver;
	}
	
	private By productList= By.xpath("//*[@id=\"inventory_container\"]/div/div");
	private By singleProduct=By.xpath("//*[@id=\"inventory_container\"]/div/div//*[@id=\"add-to-cart-sauce-labs-backpack\"]");
	private By addToCart=By.xpath("//*[@id=\"shopping_cart_container\"]/a");
	
	
	public void verifycountOfproducts() {
		List<WebElement> count= driver.findElements(productList);
		for(WebElement i: count) {
			System.out.println(i.getText());
		}
		
	}
	
	public void addProductToCart() {
		driver.findElement(singleProduct).click();
		
	}
	
	public void launchcartPage() {
		driver.findElement(addToCart).click();
		
	}

}
