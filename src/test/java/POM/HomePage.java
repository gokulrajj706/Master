package POM;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import BasePage.ConstructorClass;
import UtilsClass.utils;
import io.opentelemetry.api.internal.Utils;

public class HomePage extends ConstructorClass{

	public HomePage(WebDriver driver) {
		super(driver);
	}

	private By product = By.xpath("//h2[@class='product-title']//a[contains(text(),'Build your own expensive computer')]");
    private By addcart = By.xpath("//input[@id='add-to-cart-button-74']");
	private By carttext = By.xpath("//p[@class='content']");
    private By shoppingCart = By.xpath("//span[normalize-space()='Shopping cart']");
    private By registerbtn = By.xpath("//a[normalize-space()='Register']");
    private By loginhead = By.xpath("//a[normalize-space()='Log in']");
    private By notificationbar = By.xpath("//div[@id='bar-notification']");
    
	public void selectproduct() {
//	    utils.waitForElementlocated(driver, product, 5);
        utils.scrollToElement(driver, product);
		driver.findElement(product).click();

	}
	
//	public void clickAddtoCart() {
//		driver.findElement(addcart).click();
//	}
//	
//	public void validateCartText() {
//		String cart = driver.findElement(carttext).getText();
//	}
	
	public void clickShoppingCart() {
		utils.waitForToastDisappear(driver, notificationbar);
		utils.scrollToElement(driver, shoppingCart);
        driver.findElement(shoppingCart).click();
	}
	
	public void clickRegisterBTN() {
		driver.findElement(registerbtn).click();
	}
	
	public void clickLoginBTN() {
		driver.findElement(loginhead).click();
	}
	
}
