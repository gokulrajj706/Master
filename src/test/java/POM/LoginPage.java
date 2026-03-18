package POM;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import BasePage.ConstructorClass;
import UtilsClass.utils;

public class LoginPage extends ConstructorClass {

	public LoginPage(WebDriver driver) {
		super(driver);
	}

	private By email = By.xpath("//input[@id='Email']");
	private By password = By.xpath("//input[@id='Password']");
	private By loginBTN = By.xpath("//input[@value='Log in']");
	
	
	public void enterEmail(String Email) {
//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//		wait.until(ExpectedConditions.visibilityOfElementLocated(email));
		driver.findElement(email).sendKeys(Email);
	}
	
	public void enterPassword(String pass) {
//		utils uti = new utils(driver);
//		uti.waitForElementlocated(driver, locator, timeout) if the method is static no need to create object
		utils.waitForElementlocated(driver,password,10);
		driver.findElement(password).sendKeys(pass);
}
    public void enterLogin() {
    	driver.findElement(loginBTN).click();
    }
	
	
	
}
	
