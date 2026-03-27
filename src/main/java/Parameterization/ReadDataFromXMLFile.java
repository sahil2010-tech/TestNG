package Parameterization;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class ReadDataFromXMLFile {
public static WebDriver driver;

@Parameters({"browser","url","username","password"})
@Test
public void main(String browser,String url,String username,String password) {
	
	 if (browser.equalsIgnoreCase(browser)) {
		driver= new ChromeDriver();
	}
	 else if (browser.equalsIgnoreCase("firefox")) {
		driver = new FirefoxDriver();
	}
	 else if (browser.equalsIgnoreCase("edge")) {
		driver= new EdgeDriver();
	}
	 
	 driver.manage().window().maximize();
	 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	 
	 driver.get(url);
     driver.findElement(By.xpath("//a[@class='ico-login']")).click();
    	 driver.findElement(By.xpath("//input[@id='Email']")).sendKeys(username);
    	 driver.findElement(By.xpath("//input[@id='Password']")).sendKeys(password);
    	 driver.findElement(By.xpath("//input[@value='Log in']")).click();
    	 driver.close();
}
}
