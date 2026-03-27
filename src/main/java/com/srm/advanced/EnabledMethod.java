package com.srm.advanced;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class EnabledMethod {

	
	 @Test(priority = 2)
		public void mi() throws InterruptedException
		{
			ChromeDriver driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.get("https://www.mumbaiindians.com/");
			driver.close();
		}
	    
	    @Test(enabled = false)
	    public void csk() throws InterruptedException
	    {
	    	ChromeDriver driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.get("https://www.chennaisuperkings.com/");
			driver.close();
	    }
	    
	    @Test(priority = 1)
	    public void rcb() throws InterruptedException
	    {
	    	ChromeDriver driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.get("https://www.royalchallengers.com/");
			driver.close();
	    }
}
