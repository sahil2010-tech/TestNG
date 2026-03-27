package Assignments;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class AllGiftCardsVerify {

	@Test
	public void allGiftCards() throws IOException, InterruptedException
	{
		 SoftAssert soft = new SoftAssert();
			Properties prop = new Properties();
			FileInputStream file = new FileInputStream(".\\src\\main\\java\\DwsData.properties");
			prop.load(file);
			
			String browser= prop.getProperty("browser");
			String url = prop.getProperty("url");
			String username = prop.getProperty("username");
			String password = prop.getProperty("password");
			
			ChromeDriver driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.get(url);
			String parentHandle = driver.getWindowHandle();
			Thread.sleep(2000);
			
			driver.findElement(By.xpath("//a[@class='ico-login']")).click();
			driver.findElement(By.xpath("//input[@id='Email']")).sendKeys(username);
			driver.findElement(By.xpath("//input[@id='Password']")).sendKeys(password);
			driver.findElement(By.xpath("//input[@value='Log in']")).click();
			Thread.sleep(2000);
			
			driver.findElement(By.xpath("//a[contains(text(),'Gift Cards')]")).click();
			
			Thread.sleep(5000);
			
			driver.findElement(By.xpath("//input[@value='Add to cart']")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("//input[@class='recipient-name']")).sendKeys("Ramesh Kumar");
			Thread.sleep(1000);
			driver.findElement(By.xpath("//input[@class='recipient-email']")).sendKeys("ramesh@gmail.com");
			Thread.sleep(1000);
			driver.findElement(By.xpath("//input[@id='add-to-cart-button-1']")).click();
			Thread.sleep(2000);
			driver.navigate().back();
			Thread.sleep(2000);
			
			driver.findElement(By.xpath("(//input[@value='Add to cart'])[2]")).click();
			Thread.sleep(3000);
			driver.findElement(By.xpath("//input[@class='recipient-name']")).sendKeys("Manikandan Sir");
	        Thread.sleep(1000);
	        driver.findElement(By.xpath("//input[@class='recipient-email']")).sendKeys("manikandan@gmail.com");
	        Thread.sleep(1000);
	        driver.findElement(By.xpath("//input[@id='add-to-cart-button-2']")).click();
	        Thread.sleep(2000);
	        driver.navigate().back();
	        Thread.sleep(2000);
	        
	        driver.findElement(By.xpath("(//input[@value='Add to cart'])[3]")).click();
	        Thread.sleep(3000);
	        driver.findElement(By.xpath("//input[@class='recipient-name']")).sendKeys("Suresh Kumar");
	        Thread.sleep(1000);
	        driver.findElement(By.xpath("//textarea[@class='message']")).sendKeys("Hii Gift From Sahil Kharote");
	        Thread.sleep(1000);
	        driver.findElement(By.xpath("//input[@id='add-to-cart-button-3']")).click();
	        Thread.sleep(2000);
	        driver.navigate().back();
	        Thread.sleep(2000);
	        
	        driver.findElement(By.xpath("(//input[@value='Add to cart'])[4]")).click();
	        Thread.sleep(3000);
	        driver.findElement(By.xpath("//input[@class='recipient-name']")).sendKeys("Suresh Kumar");
	        Thread.sleep(1000);
	        driver.findElement(By.xpath("//textarea[@class='message']")).sendKeys("Hii Gift From Sahil Kharote");
	        Thread.sleep(1000);
	        driver.findElement(By.xpath("//input[@id='add-to-cart-button-4']")).click();
	        Thread.sleep(2000);
	        driver.navigate().back();
	        Thread.sleep(5000);
	        
	        driver.findElement(By.xpath("//a[@class='ico-cart']")).click();
            Thread.sleep(2000);
            
            WebElement fiveRupeeCard = driver.findElement(By.xpath("(//a[text()='$5 Virtual Gift Card'])[2]"));
            String fiveText = fiveRupeeCard.getText();
            if (fiveText.equalsIgnoreCase("$5 Virtual Gift Card")) {
            	    WebElement removeFive = driver.findElement(By.xpath("//input[@name='removefromcart']"));
            	    removeFive.click();
				soft.assertTrue(removeFive.isSelected(), "5$ Card is not added");
				System.out.println("5$ Virtual Gift Card is added Successfully.");
				System.out.println();
				Thread.sleep(2000);
			}
            
            WebElement twentyFiveCard = driver.findElement(By.xpath("(//a[text()='$25 Virtual Gift Card'])[2]"));
            String text = twentyFiveCard.getText();
            if (text.equalsIgnoreCase("$25 Virtual Gift Card")) {
				WebElement removeTwentyFive = driver.findElement(By.xpath("(//input[@name='removefromcart'])[2]"));
				removeTwentyFive.click();
				soft.assertTrue(removeTwentyFive.isSelected(),"25$ gift card not added." );
				System.out.println("25$ Virtual Gift Card is added Successfully.");
				System.out.println();
				Thread.sleep(2000);
			}
            
            WebElement fiftyCard = driver.findElement(By.xpath("(//a[text()='$50 Physical Gift Card'])[2]"));
            String fiftyText = fiftyCard.getText();
            if (fiftyText.equalsIgnoreCase("$50 Physical Gift Card")) {
				WebElement removeFifty = driver.findElement(By.xpath("(//input[@name='removefromcart'])[3]"));
				removeFifty.click();
				soft.assertTrue(removeFifty.isSelected(), "50$ gift card not added");
			    System.out.println("50$ Virtual Gift card is added Successfully.");
			    System.out.println();
			    Thread.sleep(2000);
			}
            
            WebElement hundredCard = driver.findElement(By.xpath("(//a[text()='$100 Physical Gift Card'])[2]"));
            String hundredText = hundredCard.getText();
            if (hundredText.equalsIgnoreCase("$100 Physical Gift Card")) {
				WebElement removeHundred = driver.findElement(By.xpath("(//input[@name='removefromcart'])[4]"));
				removeHundred.click();
				soft.assertTrue(removeHundred.isSelected(), "100$ gift card not added");
		     	System.out.println("100$ Virtual Gift card is added Successfully.");
			    System.out.println();
			    Thread.sleep(2000);
			}
            driver.findElement(By.xpath("//input[@name='updatecart']")).click();
            Thread.sleep(2000);
            
            driver.findElement(By.xpath("//a[@class='ico-logout']")).click();
			Thread.sleep(2000);
			driver.quit();
	}
}
