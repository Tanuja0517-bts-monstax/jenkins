package demoWebShopPOM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;
import org.openqa.selenium.support.PageFactory;

public class Registration_Page {
	public Registration_Page(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	//@FindBy @FindAll @FindBys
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
	
	public WebElement getMale() {
		return male;
	}

	public WebElement getFemale() {
		return female;
	}

	public WebElement getfName() {
		return fName;
	}

	public WebElement getlName() {
		return lName;
	}
	
	public WebElement getPwd() {
		return pwd;
	}

	public WebElement getEmail() {
		return email;
	}

	public WebElement getPass() {
		return pass;
	}

	public WebElement getcPass() {
		return cPass;
	}
	
	public WebElement getregisterBtn() {
		return registerBtn;
	}
	public void registerUser(String gender,String fn, String ln, String em, String pwd, String cpwd) {
		if(gender.equalsIgnoreCase("Female"))
			female.click();
		else if(gender.equalsIgnoreCase("Male"))
			male.click();
		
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
}
