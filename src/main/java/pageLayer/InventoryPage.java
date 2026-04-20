package pageLayer;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import baseLayer.BaseClass;

public class InventoryPage extends BaseClass{
	
	public void addItemToCart() {
		WebElement wb_addBackpack = driver.findElement(By.id("add-to-cart-sauce-labs-backpack"));
		WebElement wb_addBikeLight = driver.findElement(By.id("add-to-cart-sauce-labs-bike-light"));
		
		wb_addBackpack.click();
		wb_addBikeLight.click();
	}
	
	public void navigateToCart() {
		WebElement wb_cart = driver.findElement(By.xpath("//div[@id='shopping_cart_container']"));
		wb_cart.click();
	}

}
