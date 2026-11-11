package timepass;

import java.io.File;
import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class MultipleWindows {
	public static void main(String[] args) throws Exception {
		String expextedTitle="D&V ENGINEERING";
		WebDriver driver  = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.get("https://www.flipkart.com/");
		String parent = driver.getWindowHandle();
		
		driver.findElement(By.xpath("//input[contains(@title,'Search')]")).clear();
		driver.findElement(By.xpath("//input[contains(@title,'Search')]")).sendKeys("mobile",Keys.ENTER);
		
		
		driver.findElement(By.xpath("//a[@class='k7wcnx']")).click();
		
		driver.findElement(By.xpath("//input[contains(@title,'Search')]")).sendKeys("");
		driver.findElement(By.xpath("//input[contains(@title,'Search')]")).sendKeys("TV",Keys.ENTER);
		driver.findElement(By.xpath("//a[@class='GnxRXv']")).click();
		
		Set<String> windowss = driver.getWindowHandles();
		System.out.println("Size:"+windowss.size());
		
		for(String win:windowss) {
			driver.switchTo().window(win);
			String currWindow = driver.getTitle();
			if(currWindow.contains(parent))
				break;
		}
		
		TakesScreenshot ts = (TakesScreenshot) driver;
		File f = ts.getScreenshotAs(OutputType.FILE);
		File f1 = new File("./ss/Filee.png");
		FileHandler.copy(f, f1);
		
		driver.switchTo().window(parent);
		
		Thread.sleep(5000);
		driver.quit();
	}
}
