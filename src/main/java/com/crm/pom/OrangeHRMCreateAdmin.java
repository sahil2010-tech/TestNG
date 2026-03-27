package com.crm.pom;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import java.time.Duration;


import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class OrangeHRMCreateAdmin extends BaseClassOrangeHRM {

	@Test
	public void main() throws InterruptedException
	{
		String userName = "SahilKharote"+(int)(Math.random()*10000);
	
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        driver.findElement(By.xpath("//span[text()='Admin']")).click();	
		Thread.sleep(4000);
		
		driver.findElement(By.cssSelector(".oxd-icon.bi-plus.oxd-button-icon")).click();
		Thread.sleep(3000);
		 WebElement admin = driver.findElement(By.xpath("//div[@class='oxd-select-text--after']"));
		Thread.sleep(1000);
		admin.click();
		Thread.sleep(1000);
		
		Actions act = new Actions(driver);
		act.keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).perform();
		
		Thread.sleep(1000);
		driver.findElement(By.xpath("//input[@placeholder='Type for hints...']")).sendKeys("test");
		Thread.sleep(6000);
		act.keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).perform();
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("(//div[@class='oxd-select-text--after'])[2]")).click();
		Thread.sleep(1000);
		act.keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).perform();
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("(//input[@data-v-1f99f73c])[2]")).sendKeys(userName);
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//input[@data-v-1f99f73c])[3]")).sendKeys("sahil123");
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//input[@data-v-1f99f73c])[4]")).sendKeys("sahil123");
		Thread.sleep(1000);
		driver.findElement(By.cssSelector(".oxd-button.oxd-button--medium.oxd-button--secondary.orangehrm-left-space")).click();

       
		Thread.sleep(40000);
		for (int i = 0; i < 22; i++) {
			act.keyDown(Keys.TAB).perform();
		}
		act.sendKeys(userName).perform();
//		wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("(//input[@data-v-1f99f73c])[2]")));
//		
//		driver.findElement(By.xpath("(//input[@data-v-1f99f73c])[2]")).sendKeys(userName);
		Thread.sleep(2000);

		driver.findElement(By.cssSelector(".oxd-button.oxd-button--medium.oxd-button--secondary.orangehrm-left-space")).click();
		Thread.sleep(5000);
		act.keyDown(Keys.PAGE_DOWN).perform();
		Thread.sleep(5000);

		WebElement text = driver.findElement(By.xpath("//div[@class='oxd-table-body']/div/div/div[2]"));
		String nameText = text.getText();
		
		assertEquals(userName, nameText);
//		assertTrue(nameText.equals(userName), "Admin is not created.");
//		System.out.println();
//		System.out.println("Admin is created Successfully.");
//		System.out.println();

				
		
	}
}
