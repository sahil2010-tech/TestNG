package Assignments;

import static org.testng.Assert.assertTrue;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class VerifyDigitalProducts {

	@Test
	public void main() throws IOException, InterruptedException
	{
			Properties prop = new Properties();
			FileInputStream file = new FileInputStream(".\\src\\main\\java\\DwsData.properties");
			prop.load(file);
			
			String browser= prop.getProperty("browser");
			String url = prop.getProperty("Url");
			String username = prop.getProperty("username");
			String password = prop.getProperty("password");
			
			ChromeDriver driver = new ChromeDriver();
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
//			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
			driver.manage().window().maximize();
			driver.get(url);
			Thread.sleep(2000);
			
			driver.findElement(By.xpath("//a[@class='ico-login']")).click();
			driver.findElement(By.xpath("//input[@id='Email']")).sendKeys(username);
			driver.findElement(By.xpath("//input[@id='Password']")).sendKeys(password);
			driver.findElement(By.xpath("//input[@value='Log in']")).click();
			
			Thread.sleep(2000);
			driver.findElement(By.xpath("//a[contains(text(),'Digital downloads')]")).click();
			
			
			driver.findElement(By.xpath("(//a[contains(text(),'Digital downloads')])[1]")).click();
			Thread.sleep(3000);
			List<WebElement> products = driver.findElements(By.xpath("//input[@value='Add to cart']"));
			for (WebElement web : products) {
				web.click();
				Thread.sleep(2000);
			}
			Thread.sleep(5000);
			driver.findElement(By.xpath("//a[@class='ico-cart']")).click();
			List<WebElement> prices = driver.findElements(By.xpath("//span[@class='product-unit-price']"));
			List<Double> price = new ArrayList<>();
			for(WebElement ele : prices) {
				price.add(Double.parseDouble(ele.getText()));
			}
			double largest = Collections.max(price);
			System.out.println(largest);
			WebElement selected = driver.findElement(By.xpath("(//span[contains(text(),'"+largest+"')])[2]/parent::td/preceding-sibling::td[3]/input"));
			selected.click();
			assertTrue(selected.isSelected(), "item is not removed");
			System.out.println("Item is removed successfully");
			Thread.sleep(2000);
			driver.findElement(By.xpath("//input[@name='updatecart']")).click();
			Thread.sleep(4000);
			
			Thread.sleep(2000);
			driver.findElement(By.xpath("//a[@class='ico-logout']")).click();
			
			Thread.sleep(2000);
			
			driver.quit();
			}
	
	
}
