package com.srm.advanced;

import java.time.Duration;

import org.openqa.selenium.By;

import org.openqa.selenium.chrome.ChromeDriver;

import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;


public class DemoShopBaseClass {
	
	public static  ChromeDriver driver =new ChromeDriver();
	
	
	@BeforeClass
    public void preCondition() throws InterruptedException
    {
//        driver=new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://demowebshop.tricentis.com/");
		
    }
  
    @BeforeMethod
    public void login() throws InterruptedException
    {
    	
    	driver.findElement(By.xpath("//a[@class='ico-login']")).click();
    	driver.findElement(By.xpath("//input[@id='Email']")).sendKeys("sam123098@gmail.com");
    	Thread.sleep(1000);
    	driver.findElement(By.xpath("//input[@id='Password']")).sendKeys("sam123");
    	Thread.sleep(1000);
    	driver.findElement(By.xpath("//input[@value='Log in']")).click();
        Thread.sleep(1000);
    }
    
    @AfterMethod
    public void logout() throws InterruptedException
    {
    	Thread.sleep(2000);
    	driver.findElement(By.xpath("//a[contains(text(),'Log out')]")).click();
    }
    
    
   @AfterClass
    public void postCondition() throws InterruptedException
    {
    	Thread.sleep(2000);;
    	driver.close();
    }
   
   
}
