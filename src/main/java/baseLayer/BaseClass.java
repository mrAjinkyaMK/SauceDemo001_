package baseLayer;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class BaseClass {
	
	public static WebDriver driver;
	
	public static void init() {
		
		String url = "https://www.saucedemo.com/";
		
		ChromeOptions options = new ChromeOptions();

        // Disable save password popup
        options.addArguments("--disable-save-password-bubble");

        // Disable password manager completely
        options.setExperimentalOption("prefs", new java.util.HashMap<String, Object>() {{
            put("credentials_enable_service", false);
            put("profile.password_manager_enabled", false);
           
        }});
        
        options.addArguments("--incognito");
        options.addArguments("--user-data-dir=/tmp/clean-profile");
        options.addArguments("--disable-notifications");
		
		
		driver = new ChromeDriver(options);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
		driver.get(url);
	}

}
