package timepass;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DemoWebShopRe {
	@FindBy(id = "gender-male") 
	private WebElement male;
	
	@FindBy(id = "gender-female")
	private WebElement female;
	
	@FindAll({@FindBy(id  ="FirstName") , @FindBy(name = "FirstName")})
	private WebElement fName;
	
	@FindBy(id = "LastName")
	private WebElement lName;
	
	@FindBys({@FindBy(css  ="input[id='LastName']") , @FindBy(xpath = "//input[@name='LastName']")})
	private WebElement pwd;
	
	@FindBy(id = "Email")
	private WebElement email;
	
	@FindBy(id = "Password")
	private WebElement pass;
	
	@FindBy(id  = "ConfirmPassword")
	private WebElement cPass;

	@FindBy(id = "register-button")
	private WebElement registerBtn;

	public void registerUser(String fn, String ln, String em, String pwd, String cpwd) {
		fName.clear();
		fName.sendKeys(fn);
		lName.clear();
		lName.sendKeys(ln);
		email.clear();
		email.sendKeys(em);
		pass.clear();
		pass.sendKeys(pwd);
		cPass.clear();
		cPass.sendKeys(cpwd);
		registerBtn.click();
	}
	
	public static void main(String[] args) throws Exception {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.get("https://demowebshop.tricentis.com/");
		driver.findElement(By.linkText("Register")).click();
		
		DemoWebShopRe obj = PageFactory.initElements(driver, DemoWebShopRe.class);
		obj.registerUser("Heena", "Mehek", "heena12@gmail.com", "Heena@123", "Heena@123");
		
		Thread.sleep(3000);
		driver.quit();
	}
}
