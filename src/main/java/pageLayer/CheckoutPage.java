package pageLayer;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import baseLayer.BaseClass;

public class CheckoutPage extends BaseClass {

	public void userInfo() {
		WebElement wb_firstname = driver.findElement(By.id("first-name"));
		WebElement wb_lastname = driver.findElement(By.id("last-name"));
		WebElement wb_postal = driver.findElement(By.id("postal-code"));
		WebElement wb_continue = driver.findElement(By.id("continue"));
		
		wb_firstname.sendKeys("Amit");
		wb_lastname.sendKeys("Shah");
		wb_postal.sendKeys("75075");
		wb_continue.click();
		
	}
	
}
