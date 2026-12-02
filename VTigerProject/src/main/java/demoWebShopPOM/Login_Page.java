package demoWebShopPOM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Login_Page {
	public Login_Page(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id = "Email")
	private WebElement email;
	
	@FindBy(id = "Password")
	private WebElement pwd;
	
	@FindBy(css = "input[value='Log in']")
	private WebElement loginBtn;

	public WebElement getEmail() {
		return email;
	}

	public WebElement getPwd() {
		return pwd;
	}

	public WebElement getLoginBtn() {
		return loginBtn;
	}
	
	public void loginToUser(String un, String pass) {
		email.clear();
		email.sendKeys(un);
		pwd.clear();
		pwd.sendKeys(pass);
		loginBtn.click();
	}
}
