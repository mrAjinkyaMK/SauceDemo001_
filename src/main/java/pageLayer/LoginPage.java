package pageLayer;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import baseLayer.BaseClass;

public class LoginPage extends BaseClass {
	
	public void login() {
		WebElement wb_username = driver.findElement(By.id("user-name"));
		WebElement wb_password = driver.findElement(By.id("password"));
		WebElement wb_login = driver.findElement(By.id("login-button"));
		
		wb_username.sendKeys("standard_user");
		wb_password.sendKeys("secret_sauce");
		wb_login.click();
	}

}
