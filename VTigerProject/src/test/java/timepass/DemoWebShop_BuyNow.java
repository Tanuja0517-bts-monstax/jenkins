package timepass;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

import demoWebShopPOM.Cart_Page;
import demoWebShopPOM.Checkout_Page;
import demoWebShopPOM.Login_Page;

public class DemoWebShop_BuyNow {
	public static void main(String[] args) throws Exception {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.get("https://demowebshop.tricentis.com/");
		driver.findElement(By.linkText("Log in")).click();
		
		Login_Page lp = new Login_Page(driver);
		lp.loginToUser("sonawaletanuja55@gmail.com", "Tanuja@0803");
		driver.findElement(By.xpath("//a[@href='/cart']")).click();
		
		driver.findElement(By.partialLinkText("BOOKS")).click();
		
		driver.findElement(By.xpath("//a[text()='Computing and Internet']/ancestor::div[@class='details']/descendant::input[@value='Add to cart']")).click();
		driver.findElement(By.xpath("//li[@id='topcartlink']/a[@href='/cart']")).click();
		
		Cart_Page cp = new Cart_Page(driver);
		cp.checkingOut();
		
		Checkout_Page cop = new Checkout_Page(driver);
		cop.buyNow();
		Thread.sleep(3000);
		
		TakesScreenshot ts = (TakesScreenshot) driver;
		File f = ts.getScreenshotAs(OutputType.FILE);
		FileHandler.copy(f, new File("./ss/OrderId1.png"));
		
		Thread.sleep(3000);
		driver.quit();
	}
}
