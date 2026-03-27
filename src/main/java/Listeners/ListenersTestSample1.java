package Listeners;

import static org.testng.Assert.fail;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(com.crm.Listeners.OverrideSample1.class)
public class ListenersTestSample1 {

	@Test
	public void main() throws InterruptedException
	{
		
//		 on Success based on event Chronlogical order is diff
		
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.mumbaiindians.com/");
		System.out.println("i m from main");
		driver.close();
		
		
//		On Failure based on event Chronlogical order is diff
//		ChromeDriver driver = new ChromeDriver();
//		driver.manage().window().maximize();
//		driver.get("https://www.mumbaiindians.com/");
//		System.out.println("i m from main(@Test)");
//		fail();
//		Thread.sleep(2000);
//		driver.close();
	}
	
	@Test(priority = 1)
	public void main1() throws InterruptedException
	{
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.chennaisuperkings.com/");
		System.out.println("i m from main1");
		fail();
		driver.close();
	}
	
	@Test(priority = 2,dependsOnMethods = "main1")
	public void main3() throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.royalchallengers.com/");
		System.out.println("i m from main2");
		driver.close();
	}
}
