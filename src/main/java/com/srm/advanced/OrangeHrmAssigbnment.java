package com.srm.advanced;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class OrangeHrmAssigbnment {

	
	@BeforeSuite
	  public void assignLeave() throws InterruptedException
		{
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		
		
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		Thread.sleep(1000);
		driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("Admin");
		
		Thread.sleep(2000);
		
		
		driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("admin123");
		
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		
//	    JavascriptExecutor js=(JavascriptExecutor) driver;
	    
		WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(30));

	    
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@title='Assign Leave']")));

	  WebElement assignLeave = driver.findElement(By.xpath("//div[@title='Assign Leave']"));
	  
	  System.out.println("Assign Leave : "+assignLeave.isEnabled());
	  Thread.sleep(2000);
	  
	  driver.quit();
	    
	    
	    }
		
		@BeforeTest
		public void leaveList() throws InterruptedException
		{
			
			ChromeDriver driver = new ChromeDriver();
			driver.manage().window().maximize();
			
			
			
			driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
			Thread.sleep(1000);
			driver.findElement(By.xpath("//input[@name='username']")).sendKeys("Admin");
			
			Thread.sleep(2000);
			
			
			driver.findElement(By.xpath("//input[@name='password']")).sendKeys("admin123");
			
			Thread.sleep(2000);
			
			driver.findElement(By.xpath("//button[@type='submit']")).click();
			
//		    JavascriptExecutor js=(JavascriptExecutor) driver;
		    
			WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(30));

		    
			wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@title='Leave List']")));

		  WebElement leaveList = driver.findElement(By.xpath("//div[@title='Leave List']"));
		  
		  System.out.println("Leave List : "+leaveList.isEnabled());
		  Thread.sleep(2000);
		  
		  driver.quit();
		}
		
		
		@BeforeClass
		public void timeSheet() throws InterruptedException {
			ChromeDriver driver = new ChromeDriver();
			driver.manage().window().maximize();
			
			
			
			driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
			Thread.sleep(1000);
			driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("Admin");
			
			Thread.sleep(2000);
			
			
			driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("admin123");
			
			Thread.sleep(2000);
			
			driver.findElement(By.xpath("//button[@type='submit']")).click();
			
			
			
	        WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(30));

		    
			wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@title='Timesheets']")));

		  WebElement timeSheet = driver.findElement(By.xpath("//div[@title='Timesheets']"));
		  
		  System.out.println("Time Sheet : "+timeSheet.isEnabled());
		  Thread.sleep(2000);
		  
		  driver.quit();
			

		}
		
		@BeforeMethod
		public void applyLeave() throws InterruptedException {
			ChromeDriver driver = new ChromeDriver();
			driver.manage().window().maximize();
			
			
			
			driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
			Thread.sleep(1000);
			driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("Admin");
			
			Thread.sleep(2000);
			
			
			driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("admin123");
			
			Thread.sleep(2000);
			
			driver.findElement(By.xpath("//button[@type='submit']")).click();
			
			
			
	        WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(30));

		    
			wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@title='Apply Leave']")));

		  WebElement applyLeave = driver.findElement(By.xpath("//div[@title='Apply Leave']"));
		  
		  System.out.println("apply Leave : "+applyLeave.isEnabled());
		  Thread.sleep(2000);
		  driver.quit();
		}
		@Test
		public void myLeave() throws InterruptedException {
			ChromeDriver driver = new ChromeDriver();
			driver.manage().window().maximize();
			
			
			
			driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
			Thread.sleep(1000);
			driver.findElement(By.xpath("//input[@name='username']")).sendKeys("Admin");
			
			Thread.sleep(2000);
			
			
			driver.findElement(By.xpath("//input[@name='password']")).sendKeys("admin123");
			
			Thread.sleep(2000);
			
			driver.findElement(By.xpath("//button[@type='submit']")).click();
			
			
			
	        WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(30));

		    
			wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@title='My Leave']")));

		  WebElement myLeave = driver.findElement(By.xpath("//div[@title='My Leave']"));
		  
		  System.out.println("my Leave : "+myLeave.isEnabled());
		  Thread.sleep(2000);
		  driver.quit();
		}
		@AfterMethod()
		public void myTimeSheets() throws InterruptedException {
			ChromeDriver driver = new ChromeDriver();
			driver.manage().window().maximize();
			
			
			
			driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
			Thread.sleep(1000);
			driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("Admin");
			
			Thread.sleep(2000);
			
			
			driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("admin123");
			
			Thread.sleep(2000);
			
			driver.findElement(By.xpath("//button[@type='submit']")).click();
			
			
			
	        WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(30));

		    
			wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@title='My Timesheet']")));

		  WebElement myTimeSheets = driver.findElement(By.xpath("//div[@title='My Timesheet']"));
		  
		  System.out.println("myTimeSheets : "+myTimeSheets.isEnabled());
		  Thread.sleep(2000);
		  driver.quit();
		}
}
