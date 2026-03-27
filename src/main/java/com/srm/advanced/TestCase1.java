package com.srm.advanced;

import static org.testng.Assert.fail;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class TestCase1 {

	
	@Test
	public void main1()
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		driver.findElement(By.xpath("//input[@name='username']")).sendKeys("Admin");
		
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys("admin123");
		
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		
		WebElement applyLeave = driver.findElement(By.xpath("//button[@title='Apply Leave']"));
		
		if (applyLeave.isEnabled()) {
			applyLeave.click();
		}
		else {
			driver.close();
			fail("Apply Leave Button is disabled and that is a Defect");
		}
		
		driver.close();
		
	}
}
