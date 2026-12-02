package timepass;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(genericUtilities.ListnerImp.class)
public class OnTestFailureWithinSuccessPercentageClass {
@DataProvider
	public Object[][] data() {
		return new Object[][] {{"Hiiii"},{"Byeee"},{"hdh"},{"jhsdkc"},{"weee"} };
	}

	/*@Test(dataProvider = "data", successPercentage = 50)
	public void test(int i) {
		System.out.println("Running test with i: " + i);
		Assert.assertEquals((i % 2 == 0), true, i + " is not even");

	}*/

	@Test(successPercentage = 50, dataProvider = "data")
	public void launch(String str) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

		driver.get("https://chatgpt.com/");
		driver.findElement(By.xpath("//p[@class='placeholder']")).sendKeys(str);
		Thread.sleep(3000);
		driver.quit();
	}
}
