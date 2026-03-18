package POM;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import BasePage.ConstructorClass;
import UtilsClass.utils;

public class CheckoutPage extends ConstructorClass{

	public CheckoutPage(WebDriver driver) {
		super(driver);
	}

	private By company = By.xpath("//input[@id='BillingNewAddress_Company']");
	private By selectcountry = By.xpath("//select[@id='BillingNewAddress_CountryId']");
	private By city = By.xpath("//input[@id='BillingNewAddress_City']");
	private By address = By.xpath("//input[@id='BillingNewAddress_Address1']");
	private By postalcode = By.xpath("//input[@id='BillingNewAddress_ZipPostalCode']");
	private By phnumber = By.xpath(" //input[@id='BillingNewAddress_PhoneNumber']");
	private By shippingaddress = By.xpath("//input[@onclick='Shipping.save()']");
	private By shippingmethod = By.xpath("//input[@class='button-1 shipping-method-next-step-button']");
	
	
	public void company(String value) {
		driver.findElement(company).sendKeys(value);
	}
	
	public void selectCountry(String countryName) {
        utils.selectByVisibleText(driver, selectcountry, countryName);
    }
	
	public void city(String citie) {
		driver.findElement(city).sendKeys(citie);
	}
	 
    public void address(String Area) {
    	driver.findElement(address).sendKeys(Area);
    }
    
    public void Entercode(String code) {
    	driver.findElement(postalcode).sendKeys(code);
    }
    
    public void phonenumber(String ph) {
    	driver.findElement(phnumber).sendKeys(ph);
    }
    
    public void clickonShippingAdress() {
    	driver.findElement(shippingaddress).click();
    }
    
    public void clickonShippingMethod() {
    	driver.findElement(shippingmethod).click();
    }
    
}
