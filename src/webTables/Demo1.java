package webTables;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Demo1 {
public static void main(String[] args) {
	WebDriver dr  = new ChromeDriver();
	dr.get("https://rahulshettyacademy.com/AutomationPractice/");
	dr.manage().window().maximize();
	dr.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
	
	int columns = dr.findElements(By.xpath("//table[@name='courses']//tr[1]/th")).size();
	System.out.println(columns);
	
	int rows = dr.findElements(By.xpath("//table[@name='courses']//tr")).size();
	System.out.println(rows);
	
}
}
