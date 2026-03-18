package UtilsClass;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import BasePage.ConstructorClass;

public class utils extends ConstructorClass {
//	protected static WebDriverWait wait;
	
	public utils(WebDriver driver) {
		super(driver);
//        ConstructorClass.driver = driver; // assign static driver

	}

	public static WebElement waitForElementlocated(WebDriver driver,By locator, int timeout) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
		return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
	}
	
	public static void waitForElementClickable(WebDriver driver,By locator,int timeout) {
		WebDriverWait	wait = new WebDriverWait(driver,Duration.ofSeconds(timeout));
	    wait.until(ExpectedConditions.elementToBeClickable(locator));
	}
	
	public static void waitForinvisibilityOfElementLocated(WebDriver driver, By locator, int timeout) {
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(timeout));
			wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
	}
	
	public static void scrollToElement(WebDriver driver,By locator) {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		WebElement element = driver.findElement(locator);
		js.executeScript("arguments[0].scrollIntoView(true);", element);
	}
	
	public static void waitForToastDisappear(WebDriver driver, By locator) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(driver1 -> {
	        try {
	            WebElement element = driver1.findElement(locator);
	            return !element.isDisplayed();
	        } catch (Exception e) {
	            return true; // element gone
	        }
	    });
	}
    
	public static void selectByVisibleText(WebDriver driver, By locator, String value) {
        WebElement element = driver.findElement(locator);
		Select sel = new Select(element);
		sel.selectByVisibleText(value);
		
	}
	
	
}
