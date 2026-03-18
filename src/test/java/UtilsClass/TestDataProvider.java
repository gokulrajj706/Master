package UtilsClass;

import org.testng.annotations.DataProvider;

public class TestDataProvider {

	@DataProvider(name="loginData")
	public Object[][] getLoginData(){
		
		Object[][] data = {
				
				{"gokulrajj706@gmail.com","GOkul123"},
				{"gokulkingmaker@gmail.com","Gokul@123"},
				{"gokulgokul@gmail.com","Gokul@123"},
				{"gokul.rajj706@gmail.com","Gokul@123"},
				{"gokuldraj96@gmail.com","Gokul@123"}
		};
		return data;
	}
	
}
