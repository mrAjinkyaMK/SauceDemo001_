package pageLayer;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import baseLayer.BaseClass;

public class OverviewPage extends BaseClass{
	
	public void overview() {
		
		WebElement wb_finish = driver.findElement(By.id("finish"));
		wb_finish.click();
	}

}
