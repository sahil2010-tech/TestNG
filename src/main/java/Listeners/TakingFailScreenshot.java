package Listeners;

import static org.testng.Assert.fail;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import CrossBrowserTesting.DWSBaseClass;

@Listeners(com.crm.Listeners.TakingScreenshotOfDWSDefect.class)
public class TakingFailScreenshot extends DWSBaseClass {

	@Test(priority = 0)
	public void main1() {
		System.out.println("main1");
	}
	
	@Test(priority = 1)
	public void main2() {
		System.out.println("main2");
		fail();
	}
	
	@Test(priority = 2,dependsOnMethods = "main2")
	public void main3() {
		System.out.println("main3");
	}
}
