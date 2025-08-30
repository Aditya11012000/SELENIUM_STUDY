package coverfoxTask;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class CoverfoxText {
	 static String pinCode;
	 static  String fPincode;
	 static  String mobile;
public static void main(String[] args) throws InterruptedException, EncryptedDocumentException, IOException {
	
	FileInputStream file = new FileInputStream("C:\\ADITYA_SOFTWARE_TESTING\\SeleniumExcelFiles\\Excel1.xlsx");
	
	 Workbook wb = WorkbookFactory.create(file);
	  Sheet s1 = wb.getSheet("Sheet6"); 
	  
	  for(int i=0; i<=2;i++) {
		  if(i==0) {
			  pinCode = s1.getRow(0).getCell(i).getStringCellValue();
		  }
		  else if(i==1) {
			  fPincode = s1.getRow(0).getCell(i).getStringCellValue();
		  }
		  else if(i==2) {
			  mobile = s1.getRow(0).getCell(i).getStringCellValue();
		  }
		   
	  }
	 	
	ChromeOptions opt = new ChromeOptions();
	opt.addArguments("start-maximized");
	opt.addArguments("disable-notifications");
	
	WebDriver driver = new ChromeDriver(opt);
	driver.get("https://www.coverfox.com/");
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
	
	CoverfoxHomePage hp= new CoverfoxHomePage(driver);
	hp.selectGender();
	
	CoverfoxHealthPlan health = new CoverfoxHealthPlan(driver);
	health.clickFather();
	health.clickNext();
	
	CoverfoxMemberDetails mb= new CoverfoxMemberDetails(driver);
	mb.selectMyAge();
	mb.selectFatherAge();
	mb.clickNext();
	
	CoverfoxAddressDetails address= new CoverfoxAddressDetails(driver);
	address.enterPincode(pinCode);
	address.enterFatherPincode(fPincode);
	address.enterMobileNumber(mobile);
	address.clickContinue();
	
	CoverfoxResultPage result = new CoverfoxResultPage(driver);
	result.checkResult();
}
}
