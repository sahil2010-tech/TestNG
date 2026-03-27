package Assignments;

import static org.testng.Assert.assertTrue;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class RadioButtonsVerify {
    @Test
	public void main() throws InterruptedException, IOException
	{
    	    SoftAssert soft = new SoftAssert();
		Properties prop = new Properties();
		FileInputStream file = new FileInputStream(".\\src\\main\\java\\DwsData.properties");
		prop.load(file);
		
		String browser= prop.getProperty("browser");
		String url = prop.getProperty("Url");
		String username = prop.getProperty("username");
		String password = prop.getProperty("password");
		
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(url);
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//a[@class='ico-login']")).click();
		driver.findElement(By.xpath("//input[@id='Email']")).sendKeys(username);
		driver.findElement(By.xpath("//input[@id='Password']")).sendKeys(password);
		driver.findElement(By.xpath("//input[@value='Log in']")).click();
		Thread.sleep(2000);
		
		WebElement excellent = driver.findElement(By.xpath("//input[@id='pollanswers-1']"));
		excellent.click();
		soft.assertTrue(excellent.isSelected(), "Excellent Radio Button is not Selected");
		System.out.println("Excellent Radio button is selected.");
		
		Thread.sleep(2000);
		
		WebElement good = driver.findElement(By.xpath("//input[@id='pollanswers-2']"));
		good.click();
		soft.assertTrue(good.isSelected(), "Good Radio Button is not Selected");
		System.out.println("Good Radio button is selected.");
		
		Thread.sleep(2000);
		
		WebElement poor = driver.findElement(By.xpath("//input[@id='pollanswers-3']"));
		poor.click();
		soft.assertTrue(poor.isSelected(), "Poor Radio Button is not Selected");
		System.out.println("Poor Radio button is selected.");
		
		Thread.sleep(2000);
		WebElement veryPoor = driver.findElement(By.xpath("//input[@id='pollanswers-4']"));
		veryPoor.click();
		soft.assertTrue(veryPoor.isSelected(), "VeryPoor Radio Button is not Selected");
		System.out.println("VeryPoor Radio button is selected.");
		
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[@class='ico-logout']")).click();
		
		Thread.sleep(2000);
		
		driver.quit();
		
		
		
		
		
	}
}
