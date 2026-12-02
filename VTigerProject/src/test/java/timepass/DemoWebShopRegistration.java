package timepass;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import demoWebShopPOM.Registration_Page;

public class DemoWebShopRegistration {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.get("https://demowebshop.tricentis.com/");
		driver.findElement(By.linkText("Register")).click();
		
		Registration_Page rp = new Registration_Page(driver);
		//rp.registerUser("Rutu", "Phand", "rutup12@gmail.com", "Rutu@123", "Rutu@123");
		rp.registerUser("Male", "Abhi", "Sonawale", "abhis1@gmail.com", "Abhi@123", "Abhi@123");
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(By.linkText("Log out"))));
		driver.quit();
	}
}
