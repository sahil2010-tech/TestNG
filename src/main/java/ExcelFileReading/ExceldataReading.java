package ExcelFileReading;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.Test;

public class ExceldataReading {
   @Test
   public void main() throws EncryptedDocumentException, IOException
   {
	   FileInputStream file = new FileInputStream("C:\\SeleniumExcelSheet\\SeleniumExcel.xlsx");
	   Workbook wk = WorkbookFactory.create(file);
	   Sheet sheet = wk.getSheet("Sheet1");
	   
	  String email1 = sheet.getRow(0).getCell(0).toString();
	  System.out.println(email1);
	  
	  String pass1 = sheet.getRow(0).getCell(1).toString();
	  System.out.println(pass1);
	  
	  String email2 = sheet.getRow(1).getCell(0).toString();
	  System.out.println(email2);
	  
	  String pass2 = sheet.getRow(1).getCell(1).toString();
	  System.out.println(pass2);
	  
	 String email3 = sheet.getRow(2).getCell(0).toString();
	 System.out.println(email3);
	 
	 String pass3 = sheet.getRow(2).getCell(1).toString();
	 System.out.println(pass3);
	 
	 String email4 = sheet.getRow(3).getCell(0).toString();
	 System.out.println(email4);
	 
	 String pass4 = sheet.getRow(3).getCell(1).toString();
	 System.out.println(pass4);
   }
}
