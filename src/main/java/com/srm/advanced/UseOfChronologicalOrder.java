package com.srm.advanced;

import org.openqa.selenium.By;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import com.crm.pom.BaseClassOrangeHRM;





public class UseOfChronologicalOrder extends BaseClassOrangeHRM {
	@Test
public void beforeSuite() throws InterruptedException
{
		
//		We have given the Chronological order in Base class .
		driver.findElement(By.xpath("//a[contains(text(),'Digital downloads')]")).click();
		Thread.sleep(2000);
	}
}
