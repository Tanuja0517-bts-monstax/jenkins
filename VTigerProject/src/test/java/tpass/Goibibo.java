package tpass;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Goibibo {
	@Test
	public void flightbooking() throws InterruptedException {
		String from = "Pune";
		String to="South Korea";
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.get("https://www.goibibo.com/");
		driver.findElement(By.xpath("//span[@class='logSprite icClose']")).click();
		driver.findElement(By.id("fromCity")).click();
		driver.findElement(By.xpath("//input[contains(@class,'input--open')]")).sendKeys(from);
		driver.findElement(By.xpath("//li[contains(@id,'react-autowhatever') and contains(.,'"+from+"')]")).click();
		driver.findElement(By.id("toCity")).click();
		driver.findElement(By.xpath("//input[contains(@class,'input--open')]")).sendKeys(to);
		driver.findElement(By.xpath("//p[text()='Daegu, "+to+"']")).click();
		Thread.sleep(3000);
		
		driver.quit();
	}
}
