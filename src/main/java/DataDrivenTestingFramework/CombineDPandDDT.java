package DataDrivenTestingFramework;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Iterator;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class CombineDPandDDT {
  
	@DataProvider(name = "logindetails")
	public Object [][] main() throws EncryptedDocumentException, IOException
	{
		
		FileInputStream file = new FileInputStream("C:\\SeleniumExcelSheet\\SeleniumExcel.xlsx");
		Workbook wb = WorkbookFactory.create(file);
		Sheet st = wb.getSheet("Sheet1");
		
		int row = st.getPhysicalNumberOfRows();
		int column = st.getRow(0).getPhysicalNumberOfCells();
		
		
		/*		
        * Avoiding HardCoding By reading the data from external file(Excel file)
        * 	and storing it in an Object array
		*/
		Object [][]arr= new Object[row][column];
		
//		Static program logic.
		
//		arr[0][0]=st.getRow(0).getCell(0).toString();
//		arr[0][1]=st.getRow(0).getCell(1).toString();
//		
//		arr[1][0]=st.getRow(1).getCell(0).toString();
//		arr[1][1]=st.getRow(1).getCell(1).toString();
//		
//		arr[2][0]=st.getRow(2).getCell(0).toString();
//		arr[2][1]=st.getRow(2).getCell(1).toString();
		
		
//		Dynamic logic program.
		for (int i = 0; i < row; i++) {
			for (int j = 0; j < column; j++) {
				arr[i][j]=st.getRow(i).getCell(j).toString();
			}
		}
		return arr;
		
	}
	
	@Test(dataProvider = "logindetails")
	public void login(String userName,String password) throws InterruptedException
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		
	 	driver.findElement(By.xpath("//a[@class='ico-login']")).click();
      	driver.findElement(By.xpath("//input[@id='Email']")).sendKeys(userName);
      	Thread.sleep(1000);
    	    driver.findElement(By.xpath("//input[@id='Password']")).sendKeys(password);
    	    Thread.sleep(1000);
    	    driver.findElement(By.xpath("//input[@value='Log in']")).click();
        Thread.sleep(1000);
        
        driver.close();
	}
	
}
