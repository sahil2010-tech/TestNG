package DataDrivenTestingFramework;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.testng.annotations.Test;

public class ReadProperties {

	@Test
	public void main() throws IOException
	{
//		Step->1 Create an Properties Object
		Properties prop = new Properties();
		
//		Step->2 create an File InputStreamObject
		FileInputStream file = new FileInputStream(".\\src\\main\\java\\DwsData.properties");
		
//		Step->3 load inside properties
		prop.load(file);
		
//		Now read the data from Properties file
		
		String browser=prop.getProperty("browser");
		System.out.println("Browser Name : "+browser);
		
		String url = prop.getProperty("Url");
		System.out.println("URL : "+url);
		
		String username =prop.getProperty("username");
		System.out.println("Username : "+username);
		
		String pass = prop.getProperty("password");
		System.out.println("Password : "+pass);
	}
}
