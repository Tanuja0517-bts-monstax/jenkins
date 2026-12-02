package demoWebShopPOM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Cart_Page {
	public Cart_Page(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	@FindBy(xpath = "//input[@name='updatecart']")
	private WebElement updateCart;
	
	@FindBy(xpath = "//input[@name='continueshopping']")
	private WebElement continureShopping;
	
	@FindBy(id = "termsofservice")
	private WebElement termsOfService;
	
	@FindBy(id = "checkout")
	private WebElement checkOut;

	public WebElement getUpdateCart() {
		return updateCart;
	}

	public WebElement getContinureShopping() {
		return continureShopping;
	}

	public WebElement getTermsOfService() {
		return termsOfService;
	}

	public WebElement getCheckOut() {
		return checkOut;
	}
	
	public void checkingOut() {
		termsOfService.click();
		checkOut.click();
	}
}
