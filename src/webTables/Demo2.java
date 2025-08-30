package webTables;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Demo2 {
public static void main(String[] args) {
	WebDriver dr  = new ChromeDriver();
	dr.get("https://rahulshettyacademy.com/AutomationPractice/");
	dr.manage().window().maximize();
	dr.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
	
	int columns = dr.findElements(By.xpath("//table[@name='courses']//tr[1]/th")).size();
	int rows = dr.findElements(By.xpath("//table[@name='courses']//tr")).size();
	for(int i=1; i<=columns; i++) {
		String header = dr.findElement(By.xpath("//table[@name='courses']//tr[1]/th["+i+"]")).getText();
		System.out.println(header);
	}
	
	

	
}
}
