package timepass;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import demoWebShopPOM.Login_Page;

public class DemoWenShopLogin {
	@Test
	public void dwsLogin() throws Exception {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.get("https://demowebshop.tricentis.com/");
		driver.findElement(By.linkText("Log in")).click();
		
		Login_Page lp = new Login_Page(driver);
		lp.loginToUser("sonawaletanuja55@gmail.com", "Tanuja@0803");
		
		Thread.sleep(5000);
		driver.quit();
	}
}
