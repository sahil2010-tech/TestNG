package Groupexecution;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class MI {
    @Test(groups = "smoke")
	public void mi() throws InterruptedException
	{

		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.mumbaiindians.com/");
		Thread.sleep(5000);
		driver.close();	
	}
}
