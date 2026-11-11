package POMPages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	public LoginPage(WebDriver d) {
		PageFactory.initElements(d, this);
	}
	
	@FindBy(name = "user_name")
	private WebElement useraName;
	
	@FindBy(name = "user_password")
	private WebElement password;
	
	@FindBy(id = "submitButton")
	private WebElement login;

	public WebElement getUseraName() {
		return useraName;
	}

	public WebElement getPassword() {
		return password;
	}

	public WebElement getLogin() {
		return login;
	}

	public void loginToApplication(String un , String pwd) {
		useraName.clear();
		useraName.sendKeys(un);
		password.clear();
		password.sendKeys(pwd);
		login.click();
	}
	
}
