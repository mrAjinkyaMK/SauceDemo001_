package utilityLayer;

import org.openqa.selenium.Alert;

import baseLayer.BaseClass;

public class UtilityClass extends BaseClass{
	
	public static void timeOut(int time) throws InterruptedException {
		Thread.sleep(time);
	}
	
	public static void alertAccept() {
		Alert alt = driver.switchTo().alert();
		alt.accept();
	}
	
	

}
