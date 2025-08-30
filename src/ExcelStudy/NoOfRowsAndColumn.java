package ExcelStudy;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class NoOfRowsAndColumn {
public static void main(String[] args) throws EncryptedDocumentException, IOException {
FileInputStream file = new FileInputStream("C:\\\\ADITYA_SOFTWARE_TESTING\\\\SeleniumExcelFiles\\\\Excel1.xlsx");
Workbook wb=  WorkbookFactory.create(file);
   Sheet s1 = wb.getSheet("Sheet4");
   int totalRow=s1.getLastRowNum();
	//System.out.println(totalRow);
	int columns = s1.getRow(0).getLastCellNum();
	int totalColumn= columns-1;
//	System.out.println(totalColumn);
	for(int i=0;i<=totalRow;i++) {
		for(int j=0; j<=totalColumn;j++) {
		String value = s1.getRow(i).getCell(j).getStringCellValue();
		System.out.print(value + "    ");
		}
		System.out.println();
	}
}
}
