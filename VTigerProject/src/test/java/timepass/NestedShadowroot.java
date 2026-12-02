package timepass;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class NestedShadowroot {
	public static void open_Close() throws Exception {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.get("https://demoapps.qspiders.com/ui/shadow/nested?sublist=2");
		SearchContext host = driver.findElement( By.xpath("//div[@class='shadowOuter']")).getShadowRoot();
		WebElement ele= host.findElement(By.cssSelector("label[for='email']"));
		Actions act = new Actions(driver);
		act.sendKeys(ele,Keys.TAB,"Hiii").build().perform();
		
//		SearchContext host1 = host.findElement(By.cssSelector("section[class='shadowInner']")).getShadowRoot();
//		host1.findElement(By.cssSelector("input[id='email']")).sendKeys("Byeee");
		WebElement ele1 = driver.findElement(By.xpath("//h1[text()='Login']"));
		act.sendKeys(ele1,Keys.TAB,Keys.TAB,"Hello").perform();
		
		Thread.sleep(5000);
		driver.quit();
	}
	
	public static void main(String[] args) throws Exception {
		open_Close();
	}
}
