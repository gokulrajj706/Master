package TestClass;

import org.testng.Assert;
import org.testng.annotations.Test;

import BaseTest.Baseclass;
import POM.CartPage;
import POM.CheckoutPage;
import POM.HomePage;
import POM.LoginPage;
import POM.ProductPage;
import POM.RegisterPage;
import UtilsClass.TestDataProvider;

public class TestCase extends Baseclass {
	RegisterPage page;
	HomePage home;
	@Test(priority =1)
	public void Registeration() {
//		try {
//			home = new HomePage(driver);
//			home.clickRegisterBTN();
//			page = new RegisterPage(driver)
//			.clickonMaleBTN().enterFirstName("Google").enterLastName("Raj").enterEmail("gokulgokul1996.d@gmail.com").enterPassword("Gokul@123")
//			.enterconfirmPassword("Gokul@123").clickOnRegBTN();
//			System.out.println("successfully registered");
//			
//		} catch (Exception e) {
//          System.out.println("Registered fail");
//		}
//	    
	}
	
//	@Test(priority = 2)
//	public void Login() {
//		home = new HomePage(driver);
//		home.clickLoginBTN();
//        LoginPage login = new LoginPage(driver);
//        login.enterEmail("gokul.rajj706@gmail.com");
//        login.enterPassword("Gokul@123");
//        
//        login.enterLogin();
//        System.out.println("Enter login succesfully");
//	}
	
	
	@Test(dataProvider = "loginData",dataProviderClass = TestDataProvider.class,groups ="smoke")
	public void Login(String email,String Password) {
		HomePage home = new HomePage(driver);
		home.clickLoginBTN();
		
		LoginPage login = new LoginPage(driver);
		login.enterEmail(email);
		login.enterPassword(Password);
		login.enterLogin();
	}
	
	
	
	@Test(priority=3)
	public void AddProducts() {
    home = new HomePage(driver);
    home.selectproduct();
    ProductPage page1 = new ProductPage(driver);
    page1.clickAddtoCart();
    System.out.println("add product successfully");
//    page1.validateCartText();
    String actual = page1.validateCartText();
    Assert.assertTrue(actual.contains("The product has been added"));
    System.out.println("Get text successfully");
    home.clickShoppingCart();
    System.out.println("successfully click on top shoppingcart");
    }
	
	@Test(priority=4)
	public void checkoutproducts() {
		CartPage cart = new CartPage(driver);
	    cart.clickTickBox();
	    System.out.println("click tickbox successfully");
	    cart.clickCheckout();
	  
	}
	
	@Test(priority=5)
	public void checkoutvalidation() {
		CheckoutPage details =new CheckoutPage(driver);
		details.company("Amman");
		details.selectCountry("India");
		details.city("madurai");
		details.address("simakkal");
		details.Entercode("625001");
		details.phonenumber("2341008");
		System.out.println("sucessfully data has entered");
	}
	
}
