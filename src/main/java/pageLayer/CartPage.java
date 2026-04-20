package pageLayer;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import baseLayer.BaseClass;

public class CartPage extends BaseClass{

	public void checkout() {
		
		WebElement wb_checkout = driver.findElement(By.id("checkout")); 
		wb_checkout.click();
		
	}
	
}
