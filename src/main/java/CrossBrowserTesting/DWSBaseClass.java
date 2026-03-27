package CrossBrowserTesting;



import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;


public class DWSBaseClass {
	public static WebDriver driver = null;
	
	@BeforeClass
    public void preCondition() throws InterruptedException
    {
         String browser="Chrome";
		
		if(browser.equals("Chrome"))
		{
			driver=new ChromeDriver();
		}
		else if (browser.equals("Edge")) 
		{
		   driver = new EdgeDriver();
		}
		else if (browser.equals("FireFox")) 
		{
		    driver = new FirefoxDriver();	
		}
		
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://demowebshop.tricentis.com/");
		
    }
    @BeforeMethod
    public void login() throws InterruptedException
    {
    	
    	driver.findElement(By.xpath("//a[@class='ico-login']")).click();
    	driver.findElement(By.xpath("//input[@id='Email']")).sendKeys("sam123098@gmail.com");
    	Thread.sleep(1000);
    	driver.findElement(By.xpath("//input[@id='Password']")).sendKeys("sam123");
    	Thread.sleep(1000);
    	driver.findElement(By.xpath("//input[@value='Log in']")).click();
        Thread.sleep(1000);
    }
    
    @AfterMethod
    public void logout() throws InterruptedException
    {
    	Thread.sleep(2000);
    	driver.findElement(By.xpath("//a[contains(text(),'Log out')]")).click();
    }
    
    
   @AfterClass
    public void postCondition() throws InterruptedException
    {
    	Thread.sleep(2000);;
    	driver.close();
    }
   
   
    
}
