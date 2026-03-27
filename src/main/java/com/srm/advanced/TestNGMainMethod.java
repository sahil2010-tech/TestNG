package com.srm.advanced;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class TestNGMainMethod 
{
	@Test
	public void main() throws InterruptedException
	{
		System.out.println("WELCOME TO TESTNG");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(1000);
		
		driver.quit();
	}
}
