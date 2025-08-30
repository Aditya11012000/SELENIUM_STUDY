package webTables;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FixedHeaderTable {
public static void main(String[] args) throws InterruptedException {
	WebDriver dr  = new ChromeDriver();
	dr.get("https://rahulshettyacademy.com/AutomationPractice/");
	dr.manage().window().maximize();
	dr.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
	dr.manage().window().minimize();
	int columns = dr.findElements(By.xpath("(//table[@id='product'])[2]/thead/tr/th")).size();
	int rows = dr.findElements(By.xpath("(//table[@id='product'])[2]//tr")).size();
//	System.out.println(rows);
	
	Thread.sleep(3000);
	for(int i=1;i<=rows;i++) {
		for(int j=1;j<=columns; j++) {
			if(i==1) {
				String heading= dr.findElement(By.xpath("(//table[@id='product'])[2]/thead/tr["+i+"]/th["+j+"]")).getText();
				System.out.print(heading+"                    ");
			}
			else {
				String data = dr.findElement(By.xpath("(//table[@id='product'])[2]//tr["+(i-1)+"]/td["+j+"]")).getText();
				System.out.print(data+"                 ");
			}
		}
		System.out.println();
	}
}
}
