package com.crm.pom;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

public class BaseClassOrangeHRM {
      public static WebDriver driver=null;
      public Properties prop;
      public FileInputStream file;
      
      @BeforeClass
	public void openBrowser() throws IOException, InterruptedException
	{
		  prop = new Properties();
	      file = new FileInputStream(".\\src\\main\\java\\OrangeHRMData.properties");
	      prop.load(file);
	      
	      String browser = prop.getProperty("browser");
	      String url = prop.getProperty("url");
	      
	      if (browser.equalsIgnoreCase(browser)) {
			driver = new ChromeDriver();
		}
	      else if (browser.equalsIgnoreCase("firefox")) {
			driver= new FirefoxDriver();
		}
	      else if (browser.equalsIgnoreCase("edge")) {
			driver = new EdgeDriver();
		}
	      
	      driver.manage().window().maximize();
	      driver.get(url);
	      
	}
	@BeforeMethod
	public void login() throws InterruptedException
	{
		Thread.sleep(2000);
		  String user = prop.getProperty("username");
	      String pass = prop.getProperty("password");
	      
	      driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	      driver.findElement(By.xpath("//input[@name='username']")).sendKeys(user);
	      driver.findElement(By.xpath("//input[@name='password']")).sendKeys(pass);
	      driver.findElement(By.xpath("//button[@type='submit']")).click();
	      Thread.sleep(1000);
	}
	@AfterMethod
	public void logout() throws InterruptedException{
		{
			Thread.sleep(2000);
			driver.findElement(By.xpath("//p[@class='oxd-userdropdown-name']")).click();
			Thread.sleep(1000);
			driver.findElement(By.xpath("//a[text()='Logout']")).click();
			Thread.sleep(1000);
		}
	}
	
	@AfterClass
	public void closeBrowser()
	{
		driver.quit();
	}	
	
}
