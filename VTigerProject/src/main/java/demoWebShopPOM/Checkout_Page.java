package demoWebShopPOM;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Checkout_Page {
	public Checkout_Page(WebDriver driver ) {
		PageFactory.initElements(driver, this);
	}
	@FindBy(id = "billing-address-select")
	private WebElement billing_Address;
	
	@FindBy(xpath = "//div[@id='billing-buttons-container']/input[@title='Continue']")
	private WebElement billingAddButton;
	
	@FindBy(id = "shipping-address-select")
	private WebElement shipping_Address;
	
	@FindBy(xpath = "//div[@id='shipping-buttons-container']/input[@value='Continue']")
	private WebElement shippingAddButton;
	
	@FindBy(xpath = "//div[contains(@id,'shipping-method-b')]/input[@value='Continue']")
	private WebElement shippingMethodButton;
	
	@FindBy(xpath = "//div[contains(@id,'payment-method-b')]/input[@value='Continue']")
	private WebElement paymentMethodButton;
	
	@FindBy(xpath = "//div[contains(@id,'payment-info')]/input[@value='Continue']")
	private WebElement paymentInfoButton;
	
	@FindBy(xpath = "//input[@value='Confirm']")
	private WebElement confirm;
	
	public void buyNow() {
		billingAddButton.click();
		shippingAddButton.click();
		shippingMethodButton.click();
		paymentMethodButton.click();
		paymentInfoButton.click();
		confirm.click();
	}
}
