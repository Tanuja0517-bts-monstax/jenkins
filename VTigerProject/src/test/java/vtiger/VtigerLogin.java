package vtiger;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import POMPages.LoginPage;

public class VtigerLogin {
	public static void main(String[] args) throws Exception {
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.get("http://49.249.29.4:8888/");
		
		LoginPage lp = new LoginPage(driver);
		lp.loginToApplication("admin", "admin");
		
		Thread.sleep(5000);
		driver.quit();
	}
}
