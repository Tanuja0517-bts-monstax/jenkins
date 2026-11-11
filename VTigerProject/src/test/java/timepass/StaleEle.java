package timepass;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class StaleEle {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.get("https://demowebshop.tricentis.com/");
		WebElement ele = driver.findElement(By.xpath("//img[@alt='Tricentis Demo Web Shop']"));
		
		driver.findElement(By.linkText("Register")).click();
		
		driver.findElement(By.xpath("//img[@alt='Tricentis Demo Web Shop']")).click();
		
		
	}
}
