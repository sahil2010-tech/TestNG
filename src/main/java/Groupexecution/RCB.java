package Groupexecution;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class RCB {
    @Test(groups = "integration")
	public void rcb() throws InterruptedException
	{
	 	ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.royalchallengers.com/");
		Thread.sleep(5000);
		driver.close();
	}
}
