package com.srm.advanced;

import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import org.testng.annotations.Test;





public class QTalkTask extends DemoShopBaseClass
{
	Actions act =new Actions(driver);
    
//    @BeforeMethod
    public void addToCartGift() throws InterruptedException
    {
    	preCondition();
    	login();
    	
    	Thread.sleep(1000);
    	
    	act.keyDown(Keys.PAGE_DOWN).perform();
    	Thread.sleep(1000);
    	
    	driver.findElement(By.xpath("(//a[@href='/25-virtual-gift-card'])[4]")).click();
    	
    	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
    	driver.findElement(By.xpath("//input[@Class='recipient-name']")).sendKeys("Piyush Chincholkar");
    	
    	Thread.sleep(1000);
    	
    	driver.findElement(By.xpath("//input[@class='recipient-email']")).sendKeys("piyush@gmail.com");
    	Thread.sleep(1000);
    	
    	
    	
    	WebElement quantity = driver.findElement(By.xpath("//input[@class='qty-input']"));
    	quantity.clear();
    	Thread.sleep(1000);
    	quantity.sendKeys("2");
    	
    	Thread.sleep(1000);
    	
    	driver.findElement(By.xpath("//input[@value='Add to cart']")).click();
    	
    	Thread.sleep(2000);
    	
    	act.keyDown(Keys.PAGE_UP).perform();
    	
    	driver.findElement(By.xpath("//span[text()='Shopping cart']")).click();
    	
    	Thread.sleep(3000);    	
    	logout();
    	
        postCondition();
    	
    	
    		
    }
   
    
    @Test
    public void multipleLinks() throws InterruptedException
    {
//    		 	preCondition();
//    			login();
    			
    			String parentHandle = driver.getWindowHandle();
    			
    			Thread.sleep(1000);
    			act.keyDown(Keys.PAGE_DOWN).keyDown(Keys.PAGE_DOWN).perform();
    			
    			List<WebElement> multiple = driver.findElements(By.xpath("//div[@class='column follow-us']/ul/li/a"));
    			
    			Thread.sleep(2000);
    			
    			
    			for (WebElement ele : multiple) {
    				ele.click();
    				
    				String currURL = driver.getCurrentUrl();
    				Thread.sleep(1000);

    				if(currURL.contains("rss"))
    				{
    					Thread.sleep(1000);
    					driver.navigate().back();
    					Thread.sleep(1000);
    				}
    				
    				
    				driver.switchTo().window(parentHandle);
    				Thread.sleep(1000);
    			}
    			
    			Set<String> allHandles = driver.getWindowHandles();
    			
    			for (String str : allHandles) {
    				driver.switchTo().window(str);
    				String curr = driver.getCurrentUrl();
//    				
    				
    				if(curr.contains("facebook"))
    				{
    					
    					driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
    					driver.findElement(By.xpath("//span[contains(text(),'Create new account')]")).click();
    					
    					Thread.sleep(5000);
//    					if(curr.equals("https://www.facebook.com/reg/?entry_point=logged_out_dialog&next=%2FnopCommerce"))
//        				{
//
//        				    Thread.sleep(2000);
//        					
//        		            act.keyDown(Keys.TAB).keyDown(Keys.TAB).perform();
//        		            act.sendKeys("Sahil").perform();
//        		            Thread.sleep(2000);
//        		            act.keyDown(Keys.TAB).keyDown(Keys.TAB).sendKeys("Kharote").perform();
//        		            Thread.sleep(2000);
//        		            act.keyDown(Keys.TAB).keyDown(Keys.TAB).keyDown(Keys.TAB).sendKeys("20").perform();
//        		            Thread.sleep(2000);
//        				}
    				}
    				
    				
    			}
    			
    			driver.switchTo().window(parentHandle);
    			Thread.sleep(2000);
    			
    		   Set<String> handles = driver.getWindowHandles();
    		   
    		   for (String str : handles) {
    			   driver.switchTo().window(str);
    			String url = driver.getCurrentUrl();
    			if(url.equals("https://www.facebook.com/reg/?entry_point=logged_out_dialog&next=%2FnopCommerce"))
    			{
    		
    			    Thread.sleep(2000);
    				
    		        act.keyDown(Keys.TAB).keyDown(Keys.TAB).perform();
    		        act.sendKeys("Sahil").perform();
    		        Thread.sleep(2000);
    		        act.keyDown(Keys.TAB).keyDown(Keys.TAB).sendKeys("Kharote").perform();
    		        Thread.sleep(2000);
    		        act.keyDown(Keys.TAB).keyDown(Keys.TAB).keyDown(Keys.TAB).sendKeys("20").click().perform();
    		        Thread.sleep(2000);
    		        act.keyDown(Keys.TAB);
    		        driver.findElement(By.xpath("//div[@id='_r_3_']")).sendKeys("October");
    		        Thread.sleep(2000);
    		        act.keyDown(Keys.TAB).sendKeys("2003").perform();
    		        Thread.sleep(2000);
    		        
    			}
    		}
    		}
    
    
    
    
//   @AfterMethod
    public void digitalDownload() throws InterruptedException
    {
    	preCondition();
    	login();
    	String parentHandle = driver.getWindowHandle();
    	Thread.sleep(2000);
    	WebElement digDnld = driver.findElement(By.xpath("//a[contains(text(),'Digital downloads')]"));
    	
    		act.moveToElement(digDnld).keyDown(Keys.SHIFT).click().perform();
    	Set<String> mulHandles = driver.getWindowHandles();
    	for (String str : mulHandles) {
			if(!(mulHandles.equals(parentHandle)))
			{
				driver.switchTo().window(str);
			}
		}
    	act.keyDown(Keys.PAGE_DOWN).perform();
    	
    	List<WebElement> multipleAddToCarts = driver.findElements(By.xpath("//div[@class='add-info']/div/input"));
    	
    	for (WebElement ele : multipleAddToCarts) {
    	 multipleAddToCarts = driver.findElements(By.xpath("//div[@class='add-info']/div/input"));
			ele.click();
			Thread.sleep(1000);
		}
    	
    	
    	
    	Thread.sleep(3000);
    	driver.findElement(By.xpath("//span[@class='cart-label']")).click();
    	Thread.sleep(3000);
    	
    	Set<String> allHand = driver.getWindowHandles();
    	for (String str : allHand) {
    		
			driver.switchTo().window(str);
			String currURL = driver.getCurrentUrl();
			
			if(str.equals(parentHandle))  continue;
			
			if(currURL.equals("https://demowebshop.tricentis.com/cart"))
			{
				Thread.sleep(3000);
				driver.findElement(By.xpath("(//input[@name='removefromcart'])[2]")).click();
		    	
		    	Thread.sleep(3000);
		    	 driver.findElement(By.xpath("//input[@name='updatecart']")).click();
		    	 System.out.println("Removed Successfully !");
		    	 Thread.sleep(1000);
		    	 break;
			}
			
			
		}
    	driver.switchTo().window(parentHandle);
    	
    	 Thread.sleep(2000);
    	 
    	 logout();
    	 driver.quit();
    	 
    }
//    @AfterClass
    public void DigitalDnldLinks() throws InterruptedException
    {
    	preCondition();
    	login();
    	
    	driver.findElement(By.xpath("//a[contains(text(),'Digital downloads')]")).click();
    	Thread.sleep(2000);
    	

    	

   		WebElement multi = driver.findElement(By.xpath("//select[@id='products-orderby']"));
   		
   		Select sel = new Select(multi);
   		
   		
   		 int options = sel.getOptions().size();
   		 
   		for(int i=0;i<options;i++) 
   		{
   		
   		       multi = driver.findElement(By.xpath("//select[@id='products-orderby']"));
   		       multi.click();
   		       sel = new Select(multi);
   		    String text = sel.getFirstSelectedOption().getText();
   		 sel.selectByIndex(i);
			   System.out.println(text);
			   
			  
			   Thread.sleep(1000);
		}
   		
   		Thread.sleep(2000);
   		
   		WebElement multi1 = driver.findElement(By.xpath("//select[@id='products-viewmode']"));
   		Select sel2= new Select(multi1);

   	   int size = sel2.getOptions().size();
   		
   		for(int i=0;i<size;i++)
   		{
   		 multi1 = driver.findElement(By.xpath("//select[@id='products-viewmode']"));
   		 multi1.click();
   		sel2= new Select(multi1);
   		sel2.selectByIndex(i);
   		String text = ( sel2.getFirstSelectedOption().getText());
   		System.out.println(text);
   		
   		}
   		
   		
    	
    }
    
   
}

