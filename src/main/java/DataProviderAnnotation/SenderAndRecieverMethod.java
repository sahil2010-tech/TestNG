package DataProviderAnnotation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class SenderAndRecieverMethod {

	@DataProvider(name = "DwsLogin")
	public Object [][] sender()
	{
		Object [][] arr = new Object[3][2];
//	   Row1->idx
		arr [0][0]="Admin123@gmail.com";
		arr [0][1]="admin123";
		
//	   Row2->idx
		arr [1][0]="Admin098@gmail.com";
		arr [1][1]="admin098";
		
//	   Row3->idx
		arr [2][0]="Admin567@gmail.com";
		arr [2][1]="admin567";
		
		return arr;
		
	}
	
	@Test(dataProvider = "DwsLogin")
	public void reciever(String userName,String password) throws InterruptedException
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		
	 	driver.findElement(By.xpath("//a[@class='ico-login']")).click();
      	driver.findElement(By.xpath("//input[@id='Email']")).sendKeys(userName);
      	Thread.sleep(1000);
    	    driver.findElement(By.xpath("//input[@id='Password']")).sendKeys(password);
    	    Thread.sleep(1000);
    	    driver.findElement(By.xpath("//input[@value='Log in']")).click();
        Thread.sleep(4000);
        
        driver.close();
	}
}
