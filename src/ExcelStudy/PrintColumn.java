package ExcelStudy;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class PrintColumn {
public static void main(String[] args) throws EncryptedDocumentException, IOException, InterruptedException {
	FileInputStream file = new FileInputStream("C:\\ADITYA_SOFTWARE_TESTING\\SeleniumExcelFiles\\Excel1.xlsx");
  Workbook wb = WorkbookFactory.create(file);
 Sheet s3 = wb.getSheet("Sheet3");
 
// System.out.println(s3.getRow(5).getCell(3).getNumericCellValue());
 for(int i=5; i<=18; i++) {
	 System.out.println(s3.getRow(i).getCell(3).getNumericCellValue());
	 Thread.sleep(100);
	int r=s3.getLastRowNum();
	System.out.println(r);
 }
}
}
