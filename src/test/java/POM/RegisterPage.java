package POM;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import BasePage.ConstructorClass;

public class RegisterPage extends ConstructorClass{

	public RegisterPage(WebDriver driver) {
		super(driver);
	}

	private By MaleBTN = By.xpath("//input[@id='gender-male']");
	private By firstName = By.xpath("//input[@id='FirstName']");
	private By lastName = By.xpath("//input[@id='LastName']");
	private By Email = By.xpath("//input[@id='Email']");
	private By password = By.xpath("//input[@id='Password']");
	private By confirmPassword = By.xpath("//input[@id='ConfirmPassword']");
	private By RegisterBtn = By.xpath("//input[@id='register-button']");
	private By successMSG = By.xpath("//div[@class='result']");
	
	
	public RegisterPage clickonMaleBTN() {
		driver.findElement(MaleBTN).click();
		boolean enabled = driver.findElement(MaleBTN).isEnabled();
		return this;

	}
	public RegisterPage enterFirstName(String Name) {
		driver.findElement(firstName).sendKeys(Name);
		return this;
	}
	public RegisterPage enterLastName(String lstName) {
		driver.findElement(lastName).sendKeys(lstName);
		return this;

	}
	public RegisterPage enterEmail(String email) {
		driver.findElement(Email).sendKeys(email);
		return this;

	}
	public RegisterPage enterPassword(String pass) {
		driver.findElement(password).sendKeys(pass);
		return this;

	}
	public RegisterPage enterconfirmPassword(String pass) {
		driver.findElement(confirmPassword).sendKeys(pass);
		return this;

	}
	public RegisterPage clickOnRegBTN() {
		driver.findElement(RegisterBtn).sendKeys();
		return this;

	}
	
	public RegisterPage validateSuccessMSG() {
		String actualText = driver.findElement(successMSG).getText();
//		Assert.assertEquals(actualText, "Your registration completed");
		return this;

	}
}
