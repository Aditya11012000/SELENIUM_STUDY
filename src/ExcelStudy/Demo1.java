package ExcelStudy;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class Demo1 {
	
public static void main(String[] args) throws EncryptedDocumentException, IOException {
	FileInputStream file = new FileInputStream("C:\\ADITYA_SOFTWARE_TESTING\\SeleniumExcelFiles\\Excel1.xlsx");
	Workbook wb = WorkbookFactory.create(file);
	Sheet s1 = wb.getSheet("Sheet1");
	Sheet s2=wb.getSheet("Sheet2");
         
//	String value= wb.getSheet("Sheet1").getRow(4).getCell(3).getStringCellValue(); 
//	System.out.println(value);
//	 Cell val = WorkbookFactory.create(file).getSheet("Sheet1").getRow(4).getCell(3);
//	double v= val.getNumericCellValue();
//	System.out.println(v);

	boolean b= wb.getSheet("Sheet1").getRow(4).getCell(4).getBooleanCellValue();
	System.out.println(b);
	System.out.println(s1.getRow(4).getCell(3).getNumericCellValue());
	System.out.println(s1.getRow(4).getCell(2).getStringCellValue());
	System.out.println(s1.getRow(5).getCell(2).getStringCellValue());
	
//	System.out.println(s2.getRow(4).getCell(2).getStringCellValue());
	
	System.out.println(s1.getLastRowNum());
	System.out.println(s1.getRow(4).getLastCellNum());
	
}
}
