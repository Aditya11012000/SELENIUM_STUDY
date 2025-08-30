package ExcelStudy;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelWithDifferentTypes {
public static void main(String[] args) throws EncryptedDocumentException, IOException {
	FileInputStream file = new FileInputStream("C:\\ADITYA_SOFTWARE_TESTING\\JAVA\\Selenium\\src\\TestData\\Excel1.xlsx");
Workbook wb = WorkbookFactory.create(file);
Sheet s1 = wb.getSheet("Sheet5");
int totalRow= s1.getLastRowNum();

//For column it is returning the exact column number. So we are taking -1 to start from 0.
int totalColumn = s1.getRow(0).getLastCellNum()-1; 

for(int i=0; i<=totalRow;i++) {
	for(int j=0; j<=totalColumn; j++) {
		CellType cellType = s1.getRow(i).getCell(j).getCellType();
		if(cellType ==cellType.STRING) {
			String value = s1.getRow(i).getCell(j).getStringCellValue();
			System.out.print(value+"   ");
		}
		else if(cellType == cellType.BOOLEAN) {
			Boolean value = s1.getRow(i).getCell(j).getBooleanCellValue();
			System.out.print(value+"   ");
		}
		else if(cellType== cellType.NUMERIC) {
			Double value = s1.getRow(i).getCell(j).getNumericCellValue();
			System.out.print(value+"   ");
		}
	}
	System.out.println();
}

}
}
