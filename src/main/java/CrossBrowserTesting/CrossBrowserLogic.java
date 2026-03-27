package CrossBrowserTesting;


import org.testng.annotations.Test;




public class CrossBrowserLogic extends DWSBaseClass{

	
	@Test
	public  void main() throws InterruptedException {
		
		driver.get("https://demowebshop.tricentis.com/");
	}
}

