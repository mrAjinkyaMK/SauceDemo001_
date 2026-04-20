package testLayer;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import baseLayer.BaseClass;
import pageLayer.CartPage;
import pageLayer.CheckoutPage;
import pageLayer.InventoryPage;
import pageLayer.LoginPage;
import pageLayer.OverviewPage;
import utilityLayer.UtilityClass;

public class TestClass extends BaseClass {
	LoginPage login = new LoginPage();
	InventoryPage inventory = new InventoryPage();
	CartPage cart = new CartPage();
	CheckoutPage checkout = new CheckoutPage();
	OverviewPage overview = new OverviewPage();
	
	@BeforeClass
	public void browserSetup() {
		init();
	}
	
	@AfterClass
	public void tearDown() {
		driver.quit();
	}
	
	@Test(priority = 1)
	public void loginTest() throws InterruptedException{
		login.login();
		UtilityClass.timeOut(5000);
//		UtilityClass.alertAccept();
	}
	
	@Test(priority = 2)
	public void addItemsToCart() throws InterruptedException {
		inventory.addItemToCart();
		UtilityClass.timeOut(1000);
	}
	
	@Test(priority = 3)
	public void goToCart() throws InterruptedException{
		inventory.navigateToCart();
		UtilityClass.timeOut(1000);
	}
	
	@Test(priority = 4)
	public void checkout() throws InterruptedException{
		cart.checkout();
		UtilityClass.timeOut(1000);
	}
	
	@Test(priority = 5)
	public void oneStepCheckout() throws InterruptedException{
		checkout.userInfo();
		UtilityClass.timeOut(1000);
	}
	
	@Test(priority = 6)
	public void twoStepCheckout() throws InterruptedException{
		
	}
	
	

}
