package timepass;

import java.io.FileInputStream;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import genericUtilities.Reading_WritingDataFrom_ToExcelFile;

public class Spotify_Test {
	@DataProvider
	public String[][] singersData() throws Exception {
		// FileInputStream fis = new
		// FileInputStream("./src/test/resources/Singers.xlsx");
		Reading_WritingDataFrom_ToExcelFile excel = new Reading_WritingDataFrom_ToExcelFile();

		String obj[][] = new String[excel.getTotalNumberOfRows("Singers")][excel.getTotalNumberOfColumns("Singers")
				- 1];
		for (int i = 0; i < excel.getTotalNumberOfRows("Singers"); i++) {
			for (int j = 1; j < excel.getTotalNumberOfColumns("Singers"); j++) {
				obj[i][j - 1] = excel.readingDataFromExcelFile(i, j);
			}
		}
		return obj;
	}

	@Test(dataProvider = "singersData")
	public void getTp5Songs(String singer) throws Exception {
		// 1. Launch browser
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

		// 2. Navigate to application
		driver.get("https://open.spotify.com/");

		// 3. Closing msg
		driver.findElement(By.xpath("//button[contains(@class,'onetrust-close-btn-ui banner-')]")).click();

		// 4. Clicking on login button
		driver.findElement(By.xpath("//button[.='Log in']")).click();

		// 5. Loggin through email
		driver.findElement(By.id("username")).sendKeys("Tanuja Nagnath Sonawale");
		driver.findElement(By.xpath("//button[.='Continue']")).click();

		// 6. Entering OTP manually
		Thread.sleep(6000);

		// 7. Search for singer
		driver.findElement(By.xpath("//input[@placeholder='What do you want to play?']")).sendKeys(singer, Keys.ENTER);

		// 8. Clicking on that artist
		driver.findElement(By.xpath("//a[@title='" + singer + "']")).click();

		// 9. Getting top 5 songs and number of listeners
		List<WebElement> top5 = driver
				.findElements(By.xpath("//div[@class='orqKHP1ftRYqYmnu']|//div[@class='F_VvNCRKZ2cKj1a9']"));
		Reading_WritingDataFrom_ToExcelFile excel = new Reading_WritingDataFrom_ToExcelFile();
		excel.createSheet("Singers", singer);
		int val = 0;
		while (val < top5.size()) {
			for (int i = 0; i < 5; i++) {
				for (int j = 0; j < 2; j++) {
					if (i % 2 == 0 && j == 0) {
						excel.writeDataInSheet("Singers", singer, top5.get(val++).getText(), i, j);
					} else if (j == 1) {
						excel.writeDataInSheet("Singers", singer, top5.get(val++).getText(), i, j);
					}
				}
			}
		}

		// 10. Closing browser
		driver.quit();
	}
}
