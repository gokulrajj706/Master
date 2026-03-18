package POM;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import BasePage.ConstructorClass;
import UtilsClass.utils;

public class CartPage extends ConstructorClass {

	public CartPage(WebDriver driver) {
		super(driver);
	}

	private By tickBox = By.xpath("//input[@id='termsofservice']");
    private By checkOut = By.xpath("//button[@id='checkout']");
	private By country = By.xpath("//select[@id='CountryId']");
   
    
	public void clickTickBox() {
//		utils.waitForElementClickable(driver, tickBox, 10);
//		utils.scrollToElement(driver, tickBox);
		WebElement element = utils.waitForElementlocated(driver, tickBox, 10);
		element.click();
	}
	
	public void clickCheckout() {
		
		driver.findElement(checkOut).click();  
	}
	
	
}
