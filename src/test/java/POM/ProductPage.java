package POM;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import BasePage.ConstructorClass;
import UtilsClass.utils;

public class ProductPage extends ConstructorClass {

	public ProductPage(WebDriver driver) {
		super(driver);
	}
	
	private By addcart = By.xpath("//input[@id='add-to-cart-button-74']");
	private By carttext = By.xpath("//p[contains(.,'The product has been added')]");

	public void clickAddtoCart() {
		utils.scrollToElement(driver, addcart);
		driver.findElement(addcart).click();
	}
	
//	public String validateCartText() {
//	    return driver.findElement(carttext).getText();
//
//	}

	public String validateCartText() {

//	    WebElement element = utils.waitForElementlocated(driver, carttext, 10);
	  WebElement element=  utils.waitForElementlocated(driver, carttext, 10);
	    return element.getText().trim();

	}

}
