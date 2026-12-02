package tpass;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HindustanTime {
	public static void main(String[] args) throws Exception {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.get("https://www.hindustantimes.com/");
		
		WebElement ele=driver.findElement(By.xpath("//div[@id='adslotLazy8']"));
		
		JavascriptExecutor js = (JavascriptExecutor)driver;
		String str=(String) js.executeScript("return window.getComputedStyle(arguments[0],'::before').getPropertyValue('content');", ele);
		System.out.println(str);
		
		Thread.sleep(5000);
		driver.quit();
	}
}
