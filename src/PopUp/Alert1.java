 package PopUp;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alert1 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver dr = new ChromeDriver();
		dr.get("https://demoqa.com/alerts");
		dr.manage().window().maximize();
		Thread.sleep(2000);
		
		WebElement el=dr.findElement(By.id("promtButton"));
		Thread.sleep(2000);
		JavascriptExecutor js = (JavascriptExecutor)dr;
		js.executeScript("arguments[0].scrollIntoView(true)", el);
		
		Thread.sleep(5000);
		el.click();
		Thread.sleep(2000);
		Alert alt= dr.switchTo().alert();
		Thread.sleep(2000);
     	alt.sendKeys("Aditya");
		
		
		
//		System.out.println(alt.getText());
//		 alt.sendKeys("Aditya");
//		alt.accept();
//		alt.dismiss();
		
		
	}

}
