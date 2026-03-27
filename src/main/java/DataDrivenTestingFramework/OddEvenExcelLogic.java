package DataDrivenTestingFramework;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import org.testng.annotations.Test;

public class OddEvenExcelLogic {

	public void numbers() throws EncryptedDocumentException, IOException
	{
		FileInputStream file = new FileInputStream("C:\\SeleniumExcelSheet\\Numbers.xlsx");
		Workbook wf = WorkbookFactory.create(file);
		Sheet st = wf.getSheet("Sheet1");
		
		int row = st.getPhysicalNumberOfRows();
		int column = st.getRow(0).getPhysicalNumberOfCells();
		
		for (int i = 0; i < row; i++) {
			for (int j = 0; j < column; j++) {
				 int num = (int)st.getRow(i).getCell(j).getNumericCellValue();
				
				 if (num%2==0) {
					System.out.println(num+" : is Even.");
				}
				 else {
					System.out.println(num+" : is Odd");
				}
			}
		}
		
		
		
		
	}
	@Test(priority = 0)
	public void prime() throws EncryptedDocumentException, IOException
	{
		FileInputStream file = new FileInputStream("C:\\SeleniumExcelSheet\\Numbers.xlsx");
		Workbook wf = WorkbookFactory.create(file);
		Sheet st = wf.getSheet("Sheet1");
		
		int row = st.getPhysicalNumberOfRows();
		int column = st.getRow(0).getPhysicalNumberOfCells();
		
		for (int i = 1; i <=row; i++) {
			int cnt =0;
			for (int j = 0; j < column; j++) {
				 int num = (int)st.getRow(i).getCell(j).getNumericCellValue();
				 
				 if (num%i==0) {
					 System.out.println(num+" : is not Prome"); 
				 }
				
				else {
					System.out.println(num+" : is  Prime");
				}
		}
	}
	 
	}
}

