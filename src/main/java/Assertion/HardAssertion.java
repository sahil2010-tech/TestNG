package Assertion;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertNotNull;
import static org.testng.Assert.assertNull;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class HardAssertion {
	public static WebDriver driver=null;
//    @Test
	public void hardAssertion() throws InterruptedException
	{
		String expectedUrl ="https://demowebshop.tricentis.com/";
	    driver = new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
		driver.get("https://demowebshop.tricentis.com/");
		String actualUrl = driver.getCurrentUrl();
		
		assertEquals(actualUrl, expectedUrl);
		
		Thread.sleep(2000);
		System.out.println("I am in Demo Web Shop Page.");
		driver.close();
	}
    
//    @Test
    public void assertTrue_False() throws InterruptedException
    {
    	 driver = new ChromeDriver();
    	driver.manage().window().maximize();
    	driver.get("https://demowebshop.tricentis.com/");
    	Thread.sleep(1000);
    	
   	WebElement excellentBtn = driver.findElement(By.xpath("//input[@name='pollanswers-1']"));
   	Thread.sleep(1000);
   	
   	excellentBtn.click();
//   	
//      AssertTrue Method	
//   	Assert.assertTrue(excellentBtn.isSelected(),"Excellent RadioButton is not Selected");
   	
//   	Assert False Method.
   	assertFalse(excellentBtn.isSelected(), "Excellent button is Selected.");
   	System.out.println("Excellent button is  not Selected");
   	driver.close();
    }
    
    
    @Test
    public void assertNull_notNull() throws InterruptedException
    {
    	 assertNull(driver, "It doesnot contains Null");
    	 System.out.println("it contains Null");
    	
//    	assertNotNull(driver, "It is null");
//    	System.out.println("it does not contains null");
    	 
    	 driver= new ChromeDriver();
    	 driver.manage().window().maximize();
    	 driver.get("https://demowebshop.tricentis.com/");
    	 Thread.sleep(1000);
    	 
    	 String actualUrl = driver.getCurrentUrl();
 		
 		String expectedUrl="https://demowebshop.tricentis.com/";
		assertEquals(actualUrl, expectedUrl);
 		
 		Thread.sleep(2000);
 		System.out.println("I am in Demo Web Shop Page.");
 		driver.close();
    	 
    	
    	 
    }
    
}
