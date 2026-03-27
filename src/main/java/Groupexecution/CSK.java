package Groupexecution;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class CSK {
    @Test(groups = "function")
	public void csk() throws InterruptedException
	{
	 	ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.chennaisuperkings.com/");
		Thread.sleep(5000);
		driver.close();
	}
}
