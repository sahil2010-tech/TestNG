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

public class GiftCardVerify {

	@Test
	public void main() throws IOException, InterruptedException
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
			
			driver.findElement(By.xpath("//a[contains(text(),'Gift Cards')]")).click();
			
			Thread.sleep(3000);
			driver.findElement(By.xpath("(//input[@value='Add to cart'])[2]")).click();
			Thread.sleep(2000);
            driver.findElement(By.xpath("//input[@class='recipient-name']")).sendKeys("Manikandan Sir");
            Thread.sleep(2000);
            driver.findElement(By.xpath("//input[@class='recipient-email']")).sendKeys("manikandan@gmail.com");
            Thread.sleep(2000);
            driver.findElement(By.xpath("//input[@id='add-to-cart-button-2']")).click();
            Thread.sleep(5000);
            driver.findElement(By.xpath("//a[@class='ico-cart']")).click();
            Thread.sleep(2000);
            
            WebElement giftcard = driver.findElement(By.xpath("(//a[text()='$25 Virtual Gift Card'])[2]"));
            String text = giftcard.getText();
//            System.out.println(text);
            
            if (text.equals("$25 Virtual Gift Card")) {
				WebElement remove = driver.findElement(By.xpath("//input[@name='removefromcart']"));
				remove.click();
				assertTrue(remove.isSelected(),"It is not Gift Card" );
				System.out.println("It is an 25$ Virtual Gift Card ,Successfully added to Shopping cart.");
				System.out.println();
				Thread.sleep(2000);
				driver.findElement(By.xpath("//input[@name='updatecart']")).click();
			}
            else {
				System.out.println("It is not an 25$ Virtual Gift Card.");
			}
            
            Thread.sleep(2000);
            driver.findElement(By.xpath("//a[@class='ico-logout']")).click();
			
			Thread.sleep(2000);
			
			driver.quit();
            
            
	}
}
