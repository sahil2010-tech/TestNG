package PomElementsRead;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import com.crm.pom.OrangeHrmLoginElements;

public class OrangeHRMLoginWithPomElements {

	@Test
	public void main() throws InterruptedException
	{
		WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        Thread.sleep(2000);
        
        OrangeHrmLoginElements login = new OrangeHrmLoginElements(driver);
        login.username().sendKeys("Admin");
        Thread.sleep(1000);
        login.password().sendKeys("admin123");
        Thread.sleep(1000);
        login.loginBtn().click();
        Thread.sleep(5000);
        
        driver.quit();
		
	}
}
