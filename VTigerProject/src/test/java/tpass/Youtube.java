package tpass;

import java.time.Duration;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Youtube {
	public static void main(String[] args) throws Exception {
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--start-maximized");
		// Do not add --headless
		
		WebDriver driver = new ChromeDriver(options);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.get("https://www.youtube.com/?authuser=0");
		driver.findElement(By.name("search_query")).clear();
		driver.findElement(By.name("search_query")).sendKeys("tarakh meheta ka ulta chashama",Keys.ENTER);
		
		driver.findElement(By.tagName("ytd-video-renderer")).click();
		LocalTime time = LocalTime.now();
		int hr = time.getHour();
		int min = time.getMinute();
		int sec = time.getSecond();
		//Thread.sleep(5000);
		
		WebDriverWait wait =  new WebDriverWait(driver, Duration.ofSeconds(15));
		wait.until(ExpectedConditions.visibilityOf( driver.findElement(By.xpath("//button[@aria-label='Play (k)']"))));
		
		time = LocalTime.now();
		int hr1 = time.getHour();
		int min1 = time.getMinute();
		int sec1 = time.getSecond();
		
		System.out.println("buffering time to play the video is "+ (hr1-hr)+" hours "+ (min1-min)+ " min "+(sec1-sec)+" sec");
		Thread.sleep(60000);
		driver.navigate().refresh();
		Actions act = new Actions(driver);
		act.moveToElement(driver.findElement(By.xpath("//div[@class='ytp-timed-markers-container']"))).perform();
		
		act.clickAndHold(driver.findElement(By.xpath("//div[@class='ytp-scrubber-button ytp-swatch-background-color']"))).perform();
		act.moveToElement(driver.findElement(By.xpath("//div[@class='ytp-scrubber-button ytp-swatch-background-color']")), 120, 0).perform();
		act.release().perform();
		time = LocalTime.now();
		int hr2 = time.getHour();
		int min2 = time.getMinute();
		int sec2 = time.getSecond();
		
		wait.until(ExpectedConditions.visibilityOf( driver.findElement(By.xpath("//button[@aria-label='Play (k)']"))));
		time = LocalTime.now();
		int hr3 = time.getHour();
		int min3 = time.getMinute();
		int sec3 = time.getSecond();
		
		System.out.println("buffering time to play the video is "+ (hr3-hr2)+" hours "+ (min3-min2)+ " min "+(sec3-sec2)+" sec");
		Thread.sleep(5000);
		driver.quit();
	}
}
