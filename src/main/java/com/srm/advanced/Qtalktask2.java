package com.srm.advanced;

import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.crm.pom.BaseClassOrangeHRM;


import CrossBrowserTesting.DWSBaseClass;


public class Qtalktask2 extends DWSBaseClass {
     Actions act = new Actions(driver);
    public void multipleLinks() throws InterruptedException{
 	preCondition();
	login();
	
	String parentHandle = driver.getWindowHandle();
	
	Thread.sleep(1000);
	act.keyDown(Keys.PAGE_DOWN).keyDown(Keys.PAGE_DOWN).perform();
	
	List<WebElement> multiple = driver.findElements(By.xpath("//div[@class='column follow-us']/ul/li/a"));
	
	Thread.sleep(2000);
	
	
	for (WebElement ele : multiple) {
		ele.click();
		
		String currURL = driver.getCurrentUrl();
		Thread.sleep(1000);

		if(currURL.contains("facebook"))
		{
			
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
			driver.findElement(By.xpath("//span[contains(text(),'Create new account')]")).click();
			
		}
		if(currURL.contains("rss"))
		{
			Thread.sleep(1000);
			driver.navigate().back();
			Thread.sleep(1000);
		}
		
		
		driver.switchTo().window(parentHandle);
		Thread.sleep(1000);
	}
	
	Set<String> allHandles = driver.getWindowHandles();
	
	for (String str : allHandles) {
		driver.switchTo().window(str);
		String curr = driver.getCurrentUrl();
//		
		if(curr.contains("https://www.facebook.com/reg/?entry_point=logged_out_dialog&next=%2FnopCommerce"))
		{

		    Thread.sleep(2000);
			
            act.keyDown(Keys.TAB).keyDown(Keys.TAB).perform();
            act.sendKeys("Sahil").perform();
            Thread.sleep(2000);
            act.keyDown(Keys.TAB).keyDown(Keys.TAB).sendKeys("Kharote").perform();
            Thread.sleep(2000);
            act.keyDown(Keys.TAB).keyDown(Keys.TAB).keyDown(Keys.TAB).sendKeys("20").perform();
            Thread.sleep(2000);
		}
//		if(curr.contains("facebook"))
//		{
//			
//			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//			driver.findElement(By.xpath("//span[contains(text(),'Create new account')]")).click();
//			
//		}
		
		
	}
	
//   Set<String> handles = driver.getWindowHandles();
//   
//   for (String str : handles) {
//	String url = driver.getCurrentUrl();
//	if(url.contains("https://www.facebook.com/reg/?entry_point=logged_out_dialog&next=%2FnopCommerce"))
//	{
//
//	    Thread.sleep(2000);
//		
//        act.keyDown(Keys.TAB).keyDown(Keys.TAB).perform();
//        act.sendKeys("Sahil").perform();
//        Thread.sleep(2000);
//        act.keyDown(Keys.TAB).keyDown(Keys.TAB).sendKeys("Kharote").perform();
//        Thread.sleep(2000);
//        act.keyDown(Keys.TAB).keyDown(Keys.TAB).keyDown(Keys.TAB).sendKeys("20").perform();
//        Thread.sleep(2000);
//	}
//}
}
}
