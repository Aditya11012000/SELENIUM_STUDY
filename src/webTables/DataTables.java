package webTables;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DataTables {
public static void main(String[] args) throws InterruptedException {
	WebDriver dr  = new ChromeDriver();
	dr.get("https://datatables.net/");
	dr.manage().window().maximize();
	dr.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
//	dr.manage().window().minimize();
	
	int column = dr.findElements(By.xpath("//table[@id='example']/thead/tr/th")).size();
	int row =dr.findElements(By.xpath("//table[@id='example']//tr")).size();
	System.out.println(column);
	System.out.println(row);
//	System.out.println(dr.findElement(By.xpath("//table[@id='example']/tbody/tr[1]/td[1]")).getText());
	Thread.sleep(3000);
	//Outer loop for rows
	for(int i =1; i<row; i++) {
		//Inner for loop for columns
		for(int j=1; j<=column; j++) {
			//To print the t-header
			if(i==1) {
				String heading = dr.findElement(By.xpath("//table[@id='example']/thead/tr/th["+j+"]/span[1]")).getText();
				System.out.print(heading +"   ");
			}
			//To print the t-footer
			else if(i==12){
				String heading = dr.findElement(By.xpath("//table[@id='example']/tfoot/tr/th["+j+"]/span[1]")).getText();
				System.out.print(heading+"   ");
			}
			// To print the t-body records
			else{
				String heading = dr.findElement(By.xpath("//table[@id='example']/tbody/tr["+(i-1)+"]/td["+j+"]")).getText();
				System.out.print(heading+"   ");
//				String position = dr.findElement(By.xpath("//table[@id='example']/tbody/tr["+(i-1)+"]/td[2]")).getText();
//				String age = dr.findElement(By.xpath("//table[@id='example']/tbody/tr["+(i-1)+"]/td[4]")).getText();
//				if(position.equalsIgnoreCase("Software Engineer")) {
//					if(age.equals("38")) {
//						String heading = dr.findElement(By.xpath("//table[@id='example']/tbody/tr["+(i-1)+"]/td["+j+"]")).getText();
//						System.out.print(heading+"   ");
//					}
//				}
			}	
		}
		System.out.println();
		Thread.sleep(100);
	}
	
}
}
