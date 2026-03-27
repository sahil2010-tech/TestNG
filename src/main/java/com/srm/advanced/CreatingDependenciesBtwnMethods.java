package com.srm.advanced;

import static org.testng.Assert.fail;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class CreatingDependenciesBtwnMethods {


	 @Test(timeOut = 4000)
		public void createAccount() throws InterruptedException
		{
			ChromeDriver driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.get("https://www.mumbaiindians.com/");
			driver.close();	
//			fail("Account is not Created");
		}
	    
	    @Test(dependsOnMethods = "createAccount")
	    public void updateAccount() throws InterruptedException
	    {
	    	ChromeDriver driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.get("https://www.chennaisuperkings.com/");
			driver.close();
	    }
	    
	    @Test(dependsOnMethods = "createAccount")
	    public void deleteAccount() throws InterruptedException
	    {
	    	ChromeDriver driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.get("https://www.royalchallengers.com/");
			driver.close();
	    }
}
