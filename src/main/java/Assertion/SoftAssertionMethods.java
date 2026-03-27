package Assertion;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertNull;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.asserts.SoftAssert;

public class SoftAssertionMethods {
public static WebDriver driver=null;
	 public void softAssetMethods() throws InterruptedException
	    {
		 String expectedUrl="https://demowebshop.tricentis.com";
		 SoftAssert soft = new SoftAssert();
	    	 soft.assertNull(driver, "It doesnot contains Null");
	    	 System.out.println("it contains Null");
	    	
//	    	assertNotNull(driver, "It is null");
//	    	System.out.println("it does not contains null");
	    	 
	    	 driver= new ChromeDriver();
	    	 driver.manage().window().maximize();
	    	 driver.get("https://demowebshop.tricentis.com/");
	    	 Thread.sleep(1000);
	    	 
	    	 String actualUrl = driver.getCurrentUrl();
	 		
	 		
			soft.assertEquals(actualUrl, expectedUrl);
	 		
	 		Thread.sleep(2000);
	 		System.out.println("I am in Demo Web Shop Page.");
	 		Thread.sleep(2000);
	 		soft.assertAll();
	    	 
	    	
	    	 
	    }
}
