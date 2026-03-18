package BaseTest;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;


public class Baseclass {
	String property2;
       protected WebDriver driver;
 
  @BeforeClass
  public void configReader() throws IOException {
	 
	      Properties prop = new Properties();
	      FileInputStream file = new FileInputStream("config.properties");
	      prop.load(file);

	      String browser = prop.getProperty("browser");

	      if(browser.equalsIgnoreCase("chrome")) {
	          driver = new ChromeDriver();
	      } else {
	          driver = new EdgeDriver();
	      }

	      driver.get(prop.getProperty("url"));
//	      driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	      driver.manage().window().maximize();
//	      
	  }	  
	 
 
  
//  public void setDriver() {
//       if(property2.equalsIgnoreCase("Chrome")) {
//    	   driver = new ChromeDriver();
//       }
//       else if(property2.contains("Edge")) {
//    	   driver = new EdgeDriver();
//       }
//       else {
//    	   System.out.println("driver is not initialised");
//       }
       
//       switch (property2) {
//	case "Edge":
//		driver = new ChromeDriver();
//		break;
//	case "Chrome":
//		driver = new ChromeDriver();
//
//	default:
//		break;
//	}

  @AfterClass
  public void  tearDown() {
	  driver.quit();
  }
}
